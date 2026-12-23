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
        writeToFiles(line)
    }

    private val sessionFileName = "nova_log_" + SimpleDateFormat("MMdd_HHmmss", Locale.US).format(Date()) + ".txt"
    private var downloadUri: android.net.Uri? = null

    @Synchronized
    private fun writeToFiles(line: String) {
        val ctx = try { AppContext.instance } catch (_: Throwable) { return }
        try {
            val dir = ctx.getExternalFilesDir(null) ?: ctx.filesDir
            File(dir, "nova_log.txt").appendText(line + "\n")
        } catch (_: Throwable) {
        }
        // Public copy in the Download folder (visible in Files app / Downloads)
        try {
            val resolver = ctx.contentResolver
            if (android.os.Build.VERSION.SDK_INT >= 29) {
                if (downloadUri == null) {
                    val values = android.content.ContentValues().apply {
                        put(android.provider.MediaStore.Downloads.DISPLAY_NAME, sessionFileName)
                        put(android.provider.MediaStore.Downloads.MIME_TYPE, "text/plain")
                        put(android.provider.MediaStore.Downloads.RELATIVE_PATH, "Download")
                    }
                    downloadUri = resolver.insert(
                        android.provider.MediaStore.Downloads.EXTERNAL_CONTENT_URI, values
                    )
                }
                downloadUri?.let { uri ->
                    resolver.openOutputStream(uri, "wa")?.use { it.write((line + "\n").toByteArray()) }
                }
            } else {
                val pub = android.os.Environment.getExternalStoragePublicDirectory(
                    android.os.Environment.DIRECTORY_DOWNLOADS
                )
                File(pub, sessionFileName).appendText(line + "\n")
            }
        } catch (_: Throwable) {
        }
    }

    /** Sends System.out / System.err (println, printStackTrace) from the relay into the log. */
    fun captureStdStreams() {
        fun stream(tag: String, level: Boolean) = java.io.PrintStream(object : java.io.OutputStream() {
            private val sb = StringBuilder()
            override fun write(b: Int) {
                if (b == '\n'.code) flushLine() else sb.append(b.toChar())
            }
            private fun flushLine() {
                val s = sb.toString().trimEnd()
                sb.setLength(0)
                if (s.isNotEmpty()) add(if (level) "E" else "I", tag, s, false)
            }
        }, true)
        try {
            System.setOut(stream("out", false))
            System.setErr(stream("err", true))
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
