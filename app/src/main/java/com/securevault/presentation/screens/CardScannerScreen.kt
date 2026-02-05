package com.securevault.presentation.screens

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.view.PreviewView
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.securevault.util.CardScanner

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CardScannerScreen(
    onScanComplete: (cardNumber: String, expiryMonth: Int?, expiryYear: Int?, holderName: String?) -> Unit,
    onNavigateBack: () -> Unit
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    var hasCameraPermission by remember { mutableStateOf(false) }
    var isNavigationTriggered by remember { mutableStateOf(false) } // Prevent double nav
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var statusText by remember { mutableStateOf("Initializing camera...") }
    
    // Create PreviewView once and reuse it
    val previewView = remember { PreviewView(context) }
    val cardScanner = remember { mutableStateOf<CardScanner?>(null) }
    
    val cameraPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        hasCameraPermission = isGranted
        if (isGranted) {
            statusText = "Camera ready. Point at card..."
        } else {
            errorMessage = "Camera permission denied"
        }
    }
    
    // Initialize camera permission
    LaunchedEffect(Unit) {
        cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
    }
    
    // Initialize scanner safely once permission is granted
    LaunchedEffect(hasCameraPermission) {
        if (hasCameraPermission && cardScanner.value == null) {
            try {
                // Small delay to ensure PreviewView is fully attached
                kotlinx.coroutines.delay(300)
                
                cardScanner.value = CardScanner(
                    context = context,
                    previewView = previewView,
                    lifecycleOwner = lifecycleOwner,
                    onCardDetected = { result ->
                        // Guard against multiple navigation calls
                        if (!isNavigationTriggered && result.isValid()) {
                            isNavigationTriggered = true
                            
                            com.securevault.util.Logger.d("CardScanner", "Success! Card: ${result.cardNumber}")
                            statusText = "✓ Card found! Processing..."
                            
                            // Shutdown scanner before navigation to prevent further processing
                            cardScanner.value?.shutdown()
                            
                            // Call completion callback with scanned data
                            onScanComplete(
                                result.cardNumber!!,
                                result.expiryMonth,
                                result.expiryYear,
                                result.cardHolderName
                            )
                            
                            // Don't call onNavigateBack() - let parent handle navigation
                        }
                    },
                    onTextDetected = { text ->
                        statusText = text
                    }
                )
                cardScanner.value?.startScanning()
            } catch (e: Exception) {
                com.securevault.util.Logger.e("CardScanner", "Scanner initialization failed", e)
                errorMessage = "Camera initialization failed: ${e.message}"
            }
        }
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Scan Card") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, "Back")
                    }
                }
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            if (errorMessage != null) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Warning,
                        contentDescription = null,
                        modifier = Modifier.size(80.dp),
                        tint = MaterialTheme.colorScheme.error
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = errorMessage ?: "Unknown error",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.error,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    Button(onClick = onNavigateBack) {
                        Text("Go Back")
                    }
                }
            } else if (hasCameraPermission) {
                // AndroidView simply displays the previewView we created
                AndroidView(
                    factory = { previewView },
                    modifier = Modifier.fillMaxSize()
                )
                
                // Visual scanning frame overlay
                androidx.compose.foundation.Canvas(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .fillMaxWidth(0.9f)
                        .aspectRatio(1.586f)
                ) {
                    drawRoundRect(
                        color = androidx.compose.ui.graphics.Color.White,
                        style = androidx.compose.ui.graphics.drawscope.Stroke(width = 8f),
                        cornerRadius = androidx.compose.ui.geometry.CornerRadius(32f, 32f)
                    )
                }
                
                // Instruction text
                Text(
                    text = "Align card within frame",
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .padding(top = 100.dp),
                    style = MaterialTheme.typography.titleMedium,
                    color = androidx.compose.ui.graphics.Color.White
                )
                
                // Status Card at bottom
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .padding(bottom = 50.dp, start = 16.dp, end = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer
                        )
                    ) {
                        Text(
                            text = statusText,
                            modifier = Modifier.padding(16.dp),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            textAlign = TextAlign.Center
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    // Manual entry button
                    OutlinedButton(
                        onClick = {
                            // Shutdown scanner before navigation
                            cardScanner.value?.shutdown()
                            
                            // Navigate back without data - user will enter manually
                            onNavigateBack()
                        },
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = androidx.compose.ui.graphics.Color.White
                        )
                    ) {
                        Text("Enter Manually")
                    }
                }
                
                DisposableEffect(Unit) {
                    onDispose {
                        cardScanner.value?.shutdown()
                    }
                }
            } else if (!hasCameraPermission) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.CameraAlt,
                        contentDescription = "Camera",
                        modifier = Modifier.size(80.dp),
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "Camera permission required",
                        style = MaterialTheme.typography.titleLarge
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Please grant camera access to scan cards",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    Button(onClick = {
                        cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                    }) {
                        Text("Grant Permission")
                    }
                }
            }
        }
    }
}
