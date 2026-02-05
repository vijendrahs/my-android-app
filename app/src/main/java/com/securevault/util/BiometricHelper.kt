package com.securevault.util

import androidx.biometric.BiometricManager
import androidx.biometric.BiometricPrompt
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity
import javax.inject.Inject

class BiometricHelper @Inject constructor() {
    
    companion object {
        private const val TAG = "BiometricHelper"
    }
    
    fun canAuthenticate(activity: FragmentActivity): Int {
        val biometricManager = BiometricManager.from(activity)
        val result = biometricManager.canAuthenticate(
            BiometricManager.Authenticators.BIOMETRIC_STRONG or
            BiometricManager.Authenticators.DEVICE_CREDENTIAL
        )
        Logger.d(TAG, "canAuthenticate result: $result")
        return result
    }
    
    fun getBiometricStatus(activity: FragmentActivity): BiometricStatus {
        val biometricManager = BiometricManager.from(activity)
        
        // Check for BIOMETRIC_STRONG or DEVICE_CREDENTIAL
        val result = biometricManager.canAuthenticate(
            BiometricManager.Authenticators.BIOMETRIC_STRONG or
            BiometricManager.Authenticators.DEVICE_CREDENTIAL
        )
        
        Logger.d(TAG, "getBiometricStatus canAuthenticate result: $result")
        
        return when (result) {
            BiometricManager.BIOMETRIC_SUCCESS -> {
                Logger.d(TAG, "Biometric AVAILABLE")
                BiometricStatus.AVAILABLE
            }
            BiometricManager.BIOMETRIC_ERROR_NO_HARDWARE -> {
                Logger.e(TAG, "No biometric hardware")
                BiometricStatus.NO_HARDWARE
            }
            BiometricManager.BIOMETRIC_ERROR_HW_UNAVAILABLE -> {
                Logger.e(TAG, "Biometric hardware unavailable")
                BiometricStatus.HARDWARE_UNAVAILABLE
            }
            BiometricManager.BIOMETRIC_ERROR_NONE_ENROLLED -> {
                Logger.e(TAG, "No biometric enrolled - user needs to set up fingerprint/face in Settings")
                BiometricStatus.NOT_ENROLLED
            }
            BiometricManager.BIOMETRIC_ERROR_SECURITY_UPDATE_REQUIRED -> {
                Logger.e(TAG, "Security update required")
                BiometricStatus.SECURITY_UPDATE_REQUIRED
            }
            else -> {
                Logger.e(TAG, "Unknown biometric error: $result")
                BiometricStatus.UNKNOWN_ERROR
            }
        }
    }
    
    enum class BiometricStatus {
        AVAILABLE,
        NO_HARDWARE,
        HARDWARE_UNAVAILABLE,
        NOT_ENROLLED,
        SECURITY_UPDATE_REQUIRED,
        UNKNOWN_ERROR
    }
    
    fun authenticate(
        activity: FragmentActivity,
        title: String = "Biometric Authentication",
        subtitle: String = "Authenticate to access your vault",
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        Logger.d(TAG, "authenticate() called")
        
        // Check if we can authenticate before showing prompt
        val canAuthResult = canAuthenticate(activity)
        if (canAuthResult != BiometricManager.BIOMETRIC_SUCCESS) {
            Logger.e(TAG, "Cannot authenticate, canAuthenticate returned: $canAuthResult")
            onError("Biometric authentication not available")
            return
        }
        
        val executor = ContextCompat.getMainExecutor(activity)
        Logger.d(TAG, "Creating BiometricPrompt with FragmentActivity: ${activity.javaClass.simpleName}")
        
        val biometricPrompt = BiometricPrompt(
            activity,
            executor,
            object : BiometricPrompt.AuthenticationCallback() {
                override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                    super.onAuthenticationSucceeded(result)
                    Logger.d(TAG, "Authentication succeeded!")
                    onSuccess()
                }
                
                override fun onAuthenticationError(errorCode: Int, errString: CharSequence) {
                    super.onAuthenticationError(errorCode, errString)
                    Logger.e(TAG, "Authentication error: code=$errorCode, message=$errString")
                    
                    // Handle lockout errors
                    when (errorCode) {
                        BiometricPrompt.ERROR_LOCKOUT,
                        BiometricPrompt.ERROR_LOCKOUT_PERMANENT -> {
                            onError("Too many attempts. Please try using your device PIN/password.")
                        }
                        BiometricPrompt.ERROR_NEGATIVE_BUTTON,
                        BiometricPrompt.ERROR_USER_CANCELED -> {
                            Logger.d(TAG, "User cancelled authentication")
                            // User cancelled - don't show error
                        }
                        else -> {
                            onError(errString.toString())
                        }
                    }
                }
                
                override fun onAuthenticationFailed() {
                    super.onAuthenticationFailed()
                    Logger.w(TAG, "Authentication failed - fingerprint not recognized")
                    // Don't call onError here - just let user try again
                }
            }
        )
        
        // Use BIOMETRIC_STRONG or DEVICE_CREDENTIAL for maximum compatibility
        // NOTE: Cannot use setNegativeButtonText when DEVICE_CREDENTIAL is included
        val promptInfo = BiometricPrompt.PromptInfo.Builder()
            .setTitle(title)
            .setSubtitle(subtitle)
            .setConfirmationRequired(false)
            .setAllowedAuthenticators(
                BiometricManager.Authenticators.BIOMETRIC_STRONG or
                BiometricManager.Authenticators.DEVICE_CREDENTIAL
            )
            .build()
        
        Logger.d(TAG, "Calling biometricPrompt.authenticate()")
        biometricPrompt.authenticate(promptInfo)
        Logger.d(TAG, "biometricPrompt.authenticate() returned")
    }
}
