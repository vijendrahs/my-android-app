package com.securevault.util

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.os.Handler
import android.os.Looper

object ClipboardUtil {
    
    fun copyToClipboard(
        context: Context,
        label: String,
        text: String,
        clearAfterMs: Long = 30000 // Clear after 30 seconds
    ) {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        val clip = ClipData.newPlainText(label, text)
        clipboard.setPrimaryClip(clip)
        
        // Auto-clear clipboard after specified time for security
        Handler(Looper.getMainLooper()).postDelayed({
            clipboard.setPrimaryClip(ClipData.newPlainText("", ""))
        }, clearAfterMs)
    }
}
