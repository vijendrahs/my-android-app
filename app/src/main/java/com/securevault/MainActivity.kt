package com.securevault

import android.os.Bundle
import android.view.WindowManager
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ProcessLifecycleOwner
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.securevault.presentation.navigation.NavGraph
import com.securevault.presentation.theme.SecureVaultTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : FragmentActivity() {
    private var isAppInBackground = false
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // CRITICAL SECURITY: Prevent screenshots and screen recording
        window.setFlags(
            WindowManager.LayoutParams.FLAG_SECURE,
            WindowManager.LayoutParams.FLAG_SECURE
        )
        
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                // App is in foreground
                if (isAppInBackground) {
                    // App was in background, now coming to foreground
                    isAppInBackground = false
                }
            }
        }
        
        setContent {
            var showLockScreen by remember { mutableStateOf(false) }
            var lockScreenDebounceJob by remember { mutableStateOf<kotlinx.coroutines.Job?>(null) }
            
            DisposableEffect(Unit) {
                val callback = object : androidx.lifecycle.DefaultLifecycleObserver {
                    override fun onStop(owner: androidx.lifecycle.LifecycleOwner) {
                        // App going to background
                        isAppInBackground = true
                    }
                    
                    override fun onStart(owner: androidx.lifecycle.LifecycleOwner) {
                        // App returning from background - debounce to prevent false triggers
                        if (isAppInBackground) {
                            lockScreenDebounceJob?.cancel()
                            lockScreenDebounceJob = lifecycleScope.launch {
                                kotlinx.coroutines.delay(300)
                                showLockScreen = true
                                isAppInBackground = false
                            }
                        }
                    }
                }
                
                ProcessLifecycleOwner.get().lifecycle.addObserver(callback)
                
                onDispose {
                    lockScreenDebounceJob?.cancel()
                    ProcessLifecycleOwner.get().lifecycle.removeObserver(callback)
                }
            }
            
            SecureVaultTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    NavGraph(
                        shouldShowLockScreen = showLockScreen,
                        onLockScreenDismissed = { showLockScreen = false }
                    )
                }
            }
        }
    }
}
