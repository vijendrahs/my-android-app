package com.securevault.util

import android.content.Context
import androidx.camera.core.*
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.core.content.ContextCompat
import androidx.lifecycle.LifecycleOwner
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.latin.TextRecognizerOptions
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

class CardScanner(
    private val context: Context,
    private val previewView: PreviewView,
    private val lifecycleOwner: LifecycleOwner,
    private val onCardDetected: (CardScanResult) -> Unit,
    private val onTextDetected: (String) -> Unit = {} // Debug callback
) {
    private val textRecognizer = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)
    private val cameraExecutor: ExecutorService = Executors.newSingleThreadExecutor()
    private var isProcessing = false
    private var lastDetectionTime = 0L
    private var frameCount = 0
    
    companion object {
        private const val TAG = "CardScanner"
        private const val DETECTION_COOLDOWN = 1000L // 1 second between attempts
    }
    
    fun startScanning() {
        try {
            val cameraProviderFuture = ProcessCameraProvider.getInstance(context)
            
            cameraProviderFuture.addListener({
                try {
                    val cameraProvider = cameraProviderFuture.get()
                    
                    val preview = Preview.Builder()
                        .build()
                        .also {
                            it.setSurfaceProvider(previewView.surfaceProvider)
                        }
                    
                    val imageAnalysis = ImageAnalysis.Builder()
                        // Higher resolution helps ML Kit see embossed numbers better
                        .setTargetResolution(android.util.Size(1280, 720))
                        .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
                        .build()
                        .also {
                            it.setAnalyzer(cameraExecutor) { imageProxy ->
                                processImageProxy(imageProxy)
                            }
                        }
                    
                    val cameraSelector = CameraSelector.DEFAULT_BACK_CAMERA
                    
                    // CRITICAL: Unbind everything before binding new use cases
                    cameraProvider.unbindAll()
                    
                    cameraProvider.bindToLifecycle(
                        lifecycleOwner,
                        cameraSelector,
                        preview,
                        imageAnalysis
                    )
                    
                    Logger.d(TAG, "Camera binding successful")
                } catch (e: Exception) {
                    Logger.e(TAG, "Use case binding failed", e)
                }
            }, ContextCompat.getMainExecutor(context))
        } catch (e: Exception) {
            Logger.e(TAG, "Camera provider initialization failed", e)
        }
    }
    
    @androidx.camera.core.ExperimentalGetImage
    private fun processImageProxy(imageProxy: ImageProxy) {
        if (isProcessing) {
            imageProxy.close()
            return
        }
        
        // Cooldown to avoid overwhelming ML Kit
        val currentTime = System.currentTimeMillis()
        if (currentTime - lastDetectionTime < DETECTION_COOLDOWN) {
            imageProxy.close()
            return
        }
        
        val mediaImage = imageProxy.image
        if (mediaImage == null) {
            imageProxy.close()
            return
        }
        
        isProcessing = true
        frameCount++
        val image = InputImage.fromMediaImage(mediaImage, imageProxy.imageInfo.rotationDegrees)
        
        textRecognizer.process(image)
            .addOnSuccessListener { visionText ->
                val text = visionText.text
                
                if (text.isNotEmpty()) {
                    val result = parseCardInfo(text)
                    Logger.d(TAG, "Frame $frameCount: card=${result.cardNumber?.take(4)}****, expiry=${result.expiryMonth}/${result.expiryYear}")
                    
                    // SUCCESS: Switch to Main Thread before UI callback
                    if (result.isValid()) {
                        // Optional: Verify with Luhn algorithm for extra confidence
                        if (result.isLuhnValid()) {
                            lastDetectionTime = currentTime
                            ContextCompat.getMainExecutor(context).execute {
                                onCardDetected(result)
                            }
                        } else {
                            Logger.d(TAG, "Luhn validation failed for: ${result.cardNumber}")
                            ContextCompat.getMainExecutor(context).execute {
                                onTextDetected("🔍 Detected card number, verifying...")
                            }
                        }
                    } else if (result.hasAnyData()) {
                        // Partial data detected
                        ContextCompat.getMainExecutor(context).execute {
                            val status = buildString {
                                append("📍 Detecting: ")
                                if (result.cardNumber != null) append("Card ✓ ")
                                if (result.expiryMonth != null) append("Expiry ✓ ")
                                if (result.cardHolderName != null) append("Name ✓")
                            }
                            onTextDetected(status)
                        }
                    } else {
                        ContextCompat.getMainExecutor(context).execute {
                            onTextDetected("📷 Scanning... Position card clearly")
                        }
                    }
                } else {
                    ContextCompat.getMainExecutor(context).execute {
                        onTextDetected("📷 Scanning... Ensure good lighting")
                    }
                }
            }
            .addOnFailureListener { e ->
                Logger.e(TAG, "Text recognition failed", e)
                ContextCompat.getMainExecutor(context).execute {
                    onTextDetected("⚠️ OCR error, adjust card position")
                }
            }
            .addOnCompleteListener {
                isProcessing = false
                imageProxy.close()
            }
    }
    
    private fun parseCardInfo(text: String): CardScanResult {
        Logger.d(TAG, "=== Parsing card info ===")
        Logger.d(TAG, "Text seen: $text")
        
        // 1. CLEAN TEXT - Remove all non-numeric for number detection
        val lines = text.lines().map { it.trim() }.filter { it.isNotEmpty() }
        val allDigits = text.replace(Regex("[^0-9]"), "")
        Logger.d(TAG, "All digits: $allDigits")
        
        var cardNumber: String? = null
        
        // Strategy 1: Look for 13-16 consecutive digits
        val numberMatch = Regex("\\d{13,16}").find(allDigits)
        if (numberMatch != null) {
            val candidate = numberMatch.value
            // Filter out obviously wrong numbers (too many same digits)
            val uniqueDigits = candidate.toSet().size
            if (uniqueDigits >= 4) { // Valid cards have at least 4 different digits
                cardNumber = candidate
                Logger.d(TAG, "Found card (direct): ${candidate.take(4)}****")
            }
        }
        
        // Strategy 2: Look for patterns like "4444 5555 6666 7777"
        if (cardNumber == null) {
            val spacedPattern = Regex("(\\d{4})\\s+(\\d{4})\\s+(\\d{4})\\s+(\\d{4})")
            val spacedMatch = spacedPattern.find(text)
            if (spacedMatch != null) {
                cardNumber = spacedMatch.groupValues.drop(1).joinToString("")
                Logger.d(TAG, "Found card (spaced): ${cardNumber.take(4)}****")
            }
        }
        
        // Strategy 3: Combine lines with 4+ digits
        if (cardNumber == null) {
            val digitLines = lines
                .map { it.replace(Regex("[^0-9]"), "") }
                .filter { it.length in 4..4 } // Typically 4 digits per segment
            
            if (digitLines.size == 4) { // Exactly 4 segments = likely a card
                val combined = digitLines.joinToString("")
                if (combined.length == 16) {
                    cardNumber = combined
                    Logger.d(TAG, "Found card (4 segments): ${combined.take(4)}****")
                }
            }
        }
        
        // 2. EXPIRY - Look for MM/YY or M/YY (single or double digit month)
        var expiryMonth: Int? = null
        var expiryYear: Int? = null
        // Match both single-digit (1-9) and double-digit (01-12) months
        val expiryMatch = Regex("(0?[1-9]|1[0-2])/([0-9]{2})").find(text)
        if (expiryMatch != null) {
            val parts = expiryMatch.value.split("/")
            val monthStr = parts[0].padStart(2, '0') // Ensure 2-digit format
            expiryMonth = monthStr.toIntOrNull()
            val yy = parts[1].toIntOrNull() ?: 0
            expiryYear = 2000 + yy
            Logger.d(TAG, "Found expiry: $expiryMonth/$expiryYear")
        }
        
        // 3. NAME - Look for Uppercase lines that aren't bank names
        val name = lines.firstOrNull { line ->
            line.length in 6..26 && // Reasonable name length
            line.count { it == ' ' } in 1..3 && // 1-3 spaces (first, middle, last)
            line.all { it.isLetter() || it == ' ' } &&
            line == line.uppercase() &&
            !listOf("VISA", "MASTERCARD", "BANK", "DEBIT", "CREDIT", "AMEX", "DISCOVER", "CARD", "PLATINUM", "GOLD").any { line.contains(it) }
        }
        if (name != null) {
            Logger.d(TAG, "Found name: $name")
        }
        
        Logger.d(TAG, "=== Parse complete ===")
        
        return CardScanResult(
            cardNumber = cardNumber,
            expiryMonth = expiryMonth,
            expiryYear = expiryYear,
            cardHolderName = name
        )
    }
    
    fun shutdown() {
        cameraExecutor.shutdown()
        textRecognizer.close()
    }
}

data class CardScanResult(
    val cardNumber: String? = null,
    val expiryMonth: Int? = null,
    val expiryYear: Int? = null,
    val cardHolderName: String? = null
) {
    fun isValid(): Boolean {
        // Consider it valid if we found at least the card number with proper length
        return cardNumber != null && cardNumber.length in 13..16
    }
    
    fun hasAnyData(): Boolean {
        return cardNumber != null || expiryMonth != null || cardHolderName != null
    }
    
    // Basic Luhn algorithm validation
    fun isLuhnValid(): Boolean {
        if (cardNumber == null || cardNumber.length !in 13..16) return false
        
        var sum = 0
        var alternate = false
        for (i in cardNumber.length - 1 downTo 0) {
            var n = cardNumber[i].toString().toIntOrNull() ?: return false
            if (alternate) {
                n *= 2
                if (n > 9) n -= 9
            }
            sum += n
            alternate = !alternate
        }
        return sum % 10 == 0
    }
}
