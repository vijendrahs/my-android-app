package com.securevault.util

import android.content.ClipData
import android.content.ClipDescription
import android.content.ClipboardManager
import android.content.Context
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.os.PersistableBundle

object ClipboardUtil {
    
    fun copyToClipboard(
        context: Context,
        label: String,
        text: String,
        clearAfterMs: Long = 30000 // Clear after 30 seconds
    ) {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        val clip = ClipData.newPlainText(label, text)
        
        // Mark as sensitive for Android 13+ to prevent showing in clipboard preview
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            clip.description.extras = PersistableBundle().apply {
                putBoolean(ClipDescription.EXTRA_IS_SENSITIVE, true)
            }
        }
        
        clipboard.setPrimaryClip(clip)
        
        // Auto-clear clipboard after specified time for security
        Handler(Looper.getMainLooper()).postDelayed({
            clipboard.setPrimaryClip(ClipData.newPlainText("", ""))
        }, clearAfterMs)
    }
}
