package com.radiantbyte.novaclient.util

import android.os.Handler
import android.os.Looper
import androidx.compose.runtime.mutableStateListOf
import com.radiantbyte.novaclient.application.AppContext
import com.radiantbyte.novaclient.overlay.DebugLogOverlay
import com.radiantbyte.novaclient.overlay.OverlayManager
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * In-app debug log. Errors are shown immediately in an overlay on top of the game
 * (with Copy / Clear buttons) and also saved to Android/data/<package>/files/nova_log.txt
 */
object DebugLog {

    val lines = mutableStateListOf<String>()
    private val fmt = SimpleDateFormat("HH:mm:ss", Locale.US)
    private val main = Handler(Looper.getMainLooper())
    private var overlayShown = false

    fun info(tag: String, msg: String) = add("I", tag, msg, false)

    fun error(tag: String, msg: String, t: Throwable? = null) {
        val text = if (t != null) "$msg\n${t.stackTraceToString()}" else msg
        add("E", tag, text, true)
    }

    private fun add(level: String, tag: String, msg: String, show: Boolean) {
        val line = "${fmt.format(Date())} $level/$tag: $msg"
        main.post {
            lines.add(line)
            while (lines.size > 300) lines.removeAt(0)
            if (show) showOverlay()
        }
        try {
            val dir = AppContext.instance.getExternalFilesDir(null) ?: AppContext.instance.filesDir
            File(dir, "nova_log.txt").appendText(line + "\n")
        } catch (_: Throwable) {
        }
    }

    fun showOverlay() {
        if (overlayShown) return
        try {
            OverlayManager.showOverlayWindow(DebugLogOverlay.instance)
            overlayShown = true
        } catch (_: Throwable) {
        }
    }

    fun hideOverlay() {
        try {
            OverlayManager.dismissOverlayWindow(DebugLogOverlay.instance)
        } catch (_: Throwable) {
        }
        overlayShown = false
    }

    fun clear() {
        lines.clear()
    }

    fun asText(): String = lines.joinToString("\n")
}
