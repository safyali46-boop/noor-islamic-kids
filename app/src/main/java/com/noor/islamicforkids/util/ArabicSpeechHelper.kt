package com.noor.islamicforkids.util

import android.content.Context
import android.speech.tts.TextToSpeech
import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import java.util.Locale

class ArabicSpeechHelper(private val context: Context) {
    private var tts: TextToSpeech? = null
    private var isReady = false
    private var hasArabic = false

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val arResult = tts?.setLanguage(Locale("ar"))
                hasArabic = arResult != TextToSpeech.LANG_MISSING_DATA &&
                    arResult != TextToSpeech.LANG_NOT_SUPPORTED
                tts?.setSpeechRate(0.88f)
                isReady = true
            }
        }
    }

    fun speak(text: String) {
        if (!isReady) {
            Toast.makeText(context, "جارٍ تجهيز الصوت العربي...", Toast.LENGTH_SHORT).show()
            return
        }
        if (!hasArabic) {
            Toast.makeText(
                context,
                "الصوت العربي غير مثبت على الجهاز حاليًا (يمكنك تفعيله من إعدادات الهاتف)",
                Toast.LENGTH_LONG
            ).show()
            return
        }
        tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "noor_tts_${System.currentTimeMillis()}")
    }

    fun stop() {
        tts?.stop()
    }

    fun release() {
        tts?.stop()
        tts?.shutdown()
        tts = null
    }
}

@Composable
fun rememberArabicSpeech(): ArabicSpeechHelper {
    val context = LocalContext.current
    val helper = remember(context) { ArabicSpeechHelper(context) }
    DisposableEffect(helper) {
        onDispose { helper.release() }
    }
    return helper
}
