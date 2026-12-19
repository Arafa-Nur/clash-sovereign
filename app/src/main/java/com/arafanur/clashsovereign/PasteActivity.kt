package com.arafanur.clashsovereign

import android.app.Activity
import android.content.ClipboardManager
import android.content.Context
import android.os.Bundle
import android.widget.Toast

class PasteActivity : Activity() {
    private var handled = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (hasFocus && !handled) {
            handled = true
            readClipboardAndSave()
            finish()
        }
    }

    private fun readClipboardAndSave() {
        val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        val clip = clipboard.primaryClip
        val text = if (clip != null && clip.itemCount > 0) {
            clip.getItemAt(0).coerceToText(this)?.toString()?.trim()
        } else null

        if (text.isNullOrEmpty()) {
            Toast.makeText(this, "Clipboard is empty. Copy Clash JSON first.", Toast.LENGTH_SHORT).show()
            return
        }

        val parsed = ClashParser.parseTimers(text)
        if (parsed == null) {
            Toast.makeText(this, "Invalid Clash of Clans JSON in clipboard.", Toast.LENGTH_SHORT).show()
            return
        }

        val prefs = getSharedPreferences("clash_widget_prefs", Context.MODE_PRIVATE)
        prefs.edit().putString("village_json", text).apply()

        TimelineWidgetProvider.refreshAllWidgets(this)
        Toast.makeText(this, "Clash Sovereign timers updated!", Toast.LENGTH_SHORT).show()
    }
}
