package com.earnyourscroll.app

import android.accessibilityservice.AccessibilityService
import android.content.Intent
import android.view.accessibility.AccessibilityEvent

class AppGuardService : AccessibilityService() {
    private var blockScreenOpen = false
    private val blockedPackages = setOf(
        "com.zhiliaoapp.musically",
        "com.ss.android.ugc.trill"
    )

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event?.eventType != AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) return
        val packageName = event.packageName?.toString() ?: return
        val prefs = getSharedPreferences("focus_lock", MODE_PRIVATE)
        val shouldBlock = prefs.getBoolean("locked", false)
        if (packageName in blockedPackages && shouldBlock && !blockScreenOpen) {
            blockScreenOpen = true
            val intent = Intent(this, BlockActivity::class.java).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)
            }
            startActivity(intent)
        } else if (packageName !in blockedPackages && packageName != packageNameOfBlockScreen()) {
            blockScreenOpen = false
        }
    }

    private fun packageNameOfBlockScreen() = applicationContext.packageName

    override fun onInterrupt() {
        blockScreenOpen = false
    }
}
