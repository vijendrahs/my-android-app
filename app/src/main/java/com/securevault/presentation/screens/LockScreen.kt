package com.securevault.presentation.screens

import android.content.Intent
import android.provider.Settings
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Fingerprint
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.fragment.app.FragmentActivity
import com.securevault.util.BiometricHelper

@Composable
fun LockScreen(
    onAuthenticated: () -> Unit
) {
    val context = LocalContext.current as? FragmentActivity
    
    if (context == null) {
        // Fallback if context is not FragmentActivity
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.padding(32.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Lock,
                    contentDescription = "Lock",
                    modifier = Modifier.size(80.dp),
                    tint = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "Secure Vault",
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "Unable to initialize biometric authentication",
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center
                )
                Button(onClick = onAuthenticated) {
                    Text("Continue")
                }
            }
        }
        return
    }
    
    val biometricHelper = remember { BiometricHelper() }
    var showError by remember { mutableStateOf<String?>(null) }
    var biometricStatus by remember { mutableStateOf<BiometricHelper.BiometricStatus?>(null) }
    
    // Check status inside the effect to ensure it's fresh
    LaunchedEffect(context) {
        val status = biometricHelper.getBiometricStatus(context)
        biometricStatus = status
        
        if (status == BiometricHelper.BiometricStatus.AVAILABLE) {
            // CRITICAL: Wait 300ms for the UI to settle 
            // so the BiometricPrompt has a window to attach to.
            kotlinx.coroutines.delay(300)
            
            com.securevault.util.Logger.d("LockScreen", "Triggering biometric authentication after delay")
            
            biometricHelper.authenticate(
                activity = context,
                title = "Unlock Secure Vault",
                subtitle = "Use your fingerprint or face to unlock",
                onSuccess = onAuthenticated,
                onError = { error -> 
                    showError = error
                    com.securevault.util.Logger.e("LockScreen", "Auth Error: $error")
                }
            )
        } else {
            com.securevault.util.Logger.d("LockScreen", "Biometric not available: $status")
        }
    }
    
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp),
            modifier = Modifier.padding(32.dp)
        ) {
            Icon(
                imageVector = if (biometricStatus == BiometricHelper.BiometricStatus.AVAILABLE) 
                    Icons.Default.Fingerprint else Icons.Default.Lock,
                contentDescription = "Lock",
                modifier = Modifier.size(80.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            
            Text(
                text = "Secure Vault",
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.primary
            )
            
            when (biometricStatus) {
                BiometricHelper.BiometricStatus.AVAILABLE -> {
                    Text(
                        text = "Authenticate with fingerprint or face",
                        style = MaterialTheme.typography.bodyMedium,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    
                    if (showError != null) {
                        Card(
                            modifier = Modifier.padding(top = 8.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.errorContainer
                            )
                        ) {
                            Text(
                                text = showError!!,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onErrorContainer,
                                modifier = Modifier.padding(12.dp),
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                    
                    Button(
                        onClick = {
                            showError = null
                            biometricHelper.authenticate(
                                activity = context,
                                title = "Unlock Secure Vault",
                                subtitle = "Use fingerprint or face to unlock",
                                onSuccess = onAuthenticated,
                                onError = { error -> showError = error }
                            )
                        },
                        modifier = Modifier.padding(top = 16.dp)
                    ) {
                        Text("Unlock")
                    }
                }
                
                BiometricHelper.BiometricStatus.NOT_ENROLLED -> {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.tertiaryContainer
                        )
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "⚠️ No Lock Screen Set Up",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onTertiaryContainer
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Please set up a screen lock (fingerprint, PIN, or password) on your device to secure this app.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onTertiaryContainer
                            )
                        }
                    }
                    
                    Button(
                        onClick = {
                            try {
                                val intent = Intent(Settings.ACTION_SECURITY_SETTINGS)
                                context.startActivity(intent)
                            } catch (e: Exception) {
                                val intent = Intent(Settings.ACTION_SETTINGS)
                                context.startActivity(intent)
                            }
                        },
                        modifier = Modifier.padding(top = 16.dp)
                    ) {
                        Text("Go to Security Settings")
                    }
                    
                    OutlinedButton(
                        onClick = onAuthenticated,
                        modifier = Modifier.padding(top = 8.dp)
                    ) {
                        Text("Continue Anyway (Not Recommended)")
                    }
                }
                
                BiometricHelper.BiometricStatus.SECURITY_UPDATE_REQUIRED -> {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.errorContainer
                        )
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "Security Update Required",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onErrorContainer
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Your device needs a security update to use biometric authentication.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onErrorContainer
                            )
                        }
                    }
                    
                    Button(
                        onClick = onAuthenticated,
                        modifier = Modifier.padding(top = 16.dp)
                    ) {
                        Text("Continue")
                    }
                }
                
                BiometricHelper.BiometricStatus.NO_HARDWARE -> {
                    Text(
                        text = "This device doesn't support biometric authentication",
                        style = MaterialTheme.typography.bodyMedium,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    
                    Button(
                        onClick = onAuthenticated,
                        modifier = Modifier.padding(top = 16.dp)
                    ) {
                        Text("Continue")
                    }
                }
                
                BiometricHelper.BiometricStatus.HARDWARE_UNAVAILABLE -> {
                    Text(
                        text = "Biometric hardware is currently unavailable",
                        style = MaterialTheme.typography.bodyMedium,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    
                    Button(
                        onClick = onAuthenticated,
                        modifier = Modifier.padding(top = 16.dp)
                    ) {
                        Text("Continue")
                    }
                }
                
                else -> {
                    Text(
                        text = "Authentication unavailable",
                        style = MaterialTheme.typography.bodyMedium,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    
                    Button(
                        onClick = onAuthenticated,
                        modifier = Modifier.padding(top = 16.dp)
                    ) {
                        Text("Continue")
                    }
                }
            }
        }
    }
}
