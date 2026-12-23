package com.radiantbyte.novaclient.overlay

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.view.Gravity
import android.view.WindowManager
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.radiantbyte.novaclient.util.DebugLog

class DebugLogOverlay : OverlayWindow() {

    companion object {
        val instance by lazy { DebugLogOverlay() }
    }

    private val _layoutParams by lazy {
        super.layoutParams.apply {
            width = WindowManager.LayoutParams.WRAP_CONTENT
            height = WindowManager.LayoutParams.WRAP_CONTENT
            gravity = Gravity.CENTER
            x = 0
            y = 0
        }
    }

    override val layoutParams: WindowManager.LayoutParams
        get() = _layoutParams

    @Composable
    private fun Btn(label: String, onClick: () -> Unit) {
        Box(
            modifier = Modifier
                .padding(start = 6.dp)
                .clip(RoundedCornerShape(6.dp))
                .background(Color(0xFF3A3A55))
                .clickable { onClick() }
                .padding(horizontal = 10.dp, vertical = 5.dp)
        ) {
            Text(label, color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }
    }

    @Composable
    override fun Content() {
        val scroll = rememberScrollState()
        val lines = DebugLog.lines
        LaunchedEffect(lines.size) { scroll.scrollTo(scroll.maxValue) }

        Column(
            modifier = Modifier
                .size(width = 460.dp, height = 280.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(Color(0xEE101018))
                .padding(8.dp)
        ) {
            Row(modifier = Modifier.fillMaxWidth()) {
                Text(
                    "Nova Debug Log",
                    color = Color(0xFF8AB4FF),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                Btn("COPY") {
                    val ctx = OverlayManager.currentContext
                    (ctx?.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager)
                        ?.setPrimaryClip(ClipData.newPlainText("nova_log", DebugLog.asText()))
                }
                Btn("CLEAR") { DebugLog.clear() }
                Btn("X") { DebugLog.hideOverlay() }
            }
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 6.dp)
                    .verticalScroll(scroll)
            ) {
                Text(
                    text = if (lines.isEmpty()) "(no log yet)" else DebugLog.asText(),
                    color = Color(0xFFE6E6E6),
                    fontSize = 9.sp,
                    fontFamily = FontFamily.Monospace,
                    lineHeight = 11.sp
                )
            }
        }
    }
}
