package com.example.audio

import android.content.Context
import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale

data class AudioPlaybackState(
    val activePhraseId: String? = null,
    val isSlow: Boolean = false,
    val isPlaying: Boolean = false,
    val marathiVoiceAvailable: Boolean = true,
)

/**
 * Offline Marathi pronunciation engine using Android TextToSpeech (mr-IN with graceful hi-IN/default fallback)
 * supporting normal speed (0.95x) and slow practice speed (0.65x).
 */
class MarathiAudioManager(context: Context) {

    private val mainHandler = Handler(Looper.getMainLooper())
    private var tts: TextToSpeech? = null
    private var isReady = false

    private val _state = MutableStateFlow(AudioPlaybackState())
    val state: StateFlow<AudioPlaybackState> = _state.asStateFlow()

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                isReady = true
                configureLocale()
                tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {
                        // Already marked playing
                    }

                    override fun onDone(utteranceId: String?) {
                        mainHandler.post {
                            _state.value = _state.value.copy(isPlaying = false, activePhraseId = null)
                        }
                    }

                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        mainHandler.post {
                            _state.value = _state.value.copy(isPlaying = false, activePhraseId = null)
                        }
                    }
                })
            } else {
                _state.value = _state.value.copy(marathiVoiceAvailable = false)
            }
        }
    }

    private fun configureLocale() {
        val engine = tts ?: return
        val mrLocale = Locale("mr", "IN")
        val mrResult = engine.setLanguage(mrLocale)
        if (mrResult == TextToSpeech.LANG_MISSING_DATA || mrResult == TextToSpeech.LANG_NOT_SUPPORTED) {
            val hiResult = engine.setLanguage(Locale("hi", "IN"))
            val available = hiResult != TextToSpeech.LANG_MISSING_DATA && hiResult != TextToSpeech.LANG_NOT_SUPPORTED
            _state.value = _state.value.copy(marathiVoiceAvailable = available)
        } else {
            _state.value = _state.value.copy(marathiVoiceAvailable = true)
        }
    }

    fun speak(phraseId: String, marathiText: String, slow: Boolean = false) {
        _state.value = _state.value.copy(
            activePhraseId = phraseId,
            isSlow = slow,
            isPlaying = true,
        )
        val engine = tts
        if (engine != null && isReady && _state.value.marathiVoiceAvailable) {
            engine.setSpeechRate(if (slow) 0.65f else 0.96f)
            engine.setPitch(1.0f)
            engine.speak(marathiText, TextToSpeech.QUEUE_FLUSH, null, phraseId)
        }
        // Fallback auto-stop timer so wave animation always resolves even on silent emulators
        mainHandler.removeCallbacksAndMessages(null)
        mainHandler.postDelayed({
            if (_state.value.activePhraseId == phraseId) {
                _state.value = _state.value.copy(isPlaying = false, activePhraseId = null)
            }
        }, if (slow) 2600L else 1700L)
    }

    fun stop() {
        tts?.stop()
        mainHandler.removeCallbacksAndMessages(null)
        _state.value = _state.value.copy(isPlaying = false, activePhraseId = null)
    }

    fun release() {
        mainHandler.removeCallbacksAndMessages(null)
        tts?.stop()
        tts?.shutdown()
        tts = null
    }
}
