package com.aftab.archive.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.media.PlaybackParams
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import com.aftab.archive.data.VoiceEpisode
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.Locale

data class VoicePlayerState(
    val activeEpisode: VoiceEpisode? = null,
    val isPlaying: Boolean = false,
    val isPreparing: Boolean = false,
    val progress: Float = 0f,
    val currentTimeText: String = "00:00",
    val totalTimeText: String = "00:00",
    val speed: Float = 1.0f,
    val errorText: String? = null
)

class VoiceAudioController(
    context: Context,
    private val scope: CoroutineScope
) {
    private val appContext = context.applicationContext
    private var mediaPlayer: MediaPlayer? = null
    private var tts: TextToSpeech? = null
    private var ttsReady = false
    private var progressJob: Job? = null
    private var simDurationMs: Long = 35_000L
    private var simElapsedMs: Long = 0L

    private val _state = MutableStateFlow(VoicePlayerState())
    val state: StateFlow<VoicePlayerState> = _state.asStateFlow()

    val speeds = listOf(1.0f, 1.25f, 1.5f)

    init {
        tts = TextToSpeech(appContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                ttsReady = true
                tts?.language = Locale("en", "IN")
                tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {}
                    override fun onDone(utteranceId: String?) {
                        scope.launch(Dispatchers.Main) {
                            stopProgressJob()
                            _state.value = _state.value.copy(
                                isPlaying = false,
                                progress = 1f,
                                currentTimeText = _state.value.totalTimeText
                            )
                        }
                    }

                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        scope.launch(Dispatchers.Main) {
                            stopProgressJob()
                            _state.value = _state.value.copy(isPlaying = false)
                        }
                    }
                })
            }
        }
    }

    fun selectEpisode(episode: VoiceEpisode) {
        stopPlaybackInternal()
        simElapsedMs = 0L
        simDurationMs = parseDurationMs(episode.duration).coerceAtLeast(15_000L)
        _state.value = _state.value.copy(
            activeEpisode = episode,
            isPlaying = false,
            isPreparing = false,
            progress = 0f,
            currentTimeText = "00:00",
            totalTimeText = episode.duration.ifBlank { formatMs(simDurationMs) },
            errorText = null
        )
    }

    fun togglePlayPause() {
        val current = _state.value
        val ep = current.activeEpisode ?: return

        if (current.isPlaying) {
            pausePlayback()
            return
        }

        if (ep.mediaUrl.isNotBlank()) {
            val mp = mediaPlayer
            if (mp != null) {
                runCatching {
                    applyMediaSpeed(mp, current.speed)
                    mp.start()
                    _state.value = current.copy(isPlaying = true, errorText = null)
                    startMediaProgressJob()
                }.onFailure {
                    prepareAndPlayRemote(ep)
                }
            } else {
                prepareAndPlayRemote(ep)
            }
        } else {
            startSpokenTranscriptPlayback(ep)
        }
    }

    private fun prepareAndPlayRemote(ep: VoiceEpisode) {
        releaseMediaPlayer()
        _state.value = _state.value.copy(isPreparing = true, errorText = null)
        val mp = MediaPlayer()
        mediaPlayer = mp
        runCatching {
            mp.setAudioAttributes(
                AudioAttributes.Builder()
                    .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                    .setUsage(AudioAttributes.USAGE_MEDIA)
                    .build()
            )
            mp.setDataSource(ep.mediaUrl)
            mp.setOnPreparedListener { player ->
                applyMediaSpeed(player, _state.value.speed)
                player.start()
                val dur = player.duration.takeIf { it > 0 }?.toLong() ?: simDurationMs
                _state.value = _state.value.copy(
                    isPreparing = false,
                    isPlaying = true,
                    totalTimeText = formatMs(dur)
                )
                startMediaProgressJob()
            }
            mp.setOnCompletionListener {
                stopProgressJob()
                _state.value = _state.value.copy(
                    isPlaying = false,
                    progress = 1f,
                    currentTimeText = _state.value.totalTimeText
                )
            }
            mp.setOnErrorListener { _, _, _ ->
                stopProgressJob()
                _state.value = _state.value.copy(
                    isPreparing = false,
                    isPlaying = false,
                    errorText = "Audio stream load nahi ho saka — transcript padh sakte ho."
                )
                true
            }
            mp.prepareAsync()
        }.onFailure {
            _state.value = _state.value.copy(
                isPreparing = false,
                isPlaying = false,
                errorText = "Unable to stream audio URL."
            )
        }
    }

    private fun startSpokenTranscriptPlayback(ep: VoiceEpisode) {
        if (ttsReady && ep.transcript.isNotBlank()) {
            tts?.setSpeechRate(_state.value.speed)
            tts?.speak(ep.transcript, TextToSpeech.QUEUE_FLUSH, null, ep.id)
        }
        _state.value = _state.value.copy(isPlaying = true, errorText = null)
        startSimulatedProgressJob()
    }

    private fun pausePlayback() {
        stopProgressJob()
        mediaPlayer?.let { if (it.isPlaying) it.pause() }
        if (ttsReady) tts?.stop()
        _state.value = _state.value.copy(isPlaying = false)
    }

    fun seekTo(fraction: Float) {
        val clamped = fraction.coerceIn(0f, 1f)
        val mp = mediaPlayer
        if (mp != null && _state.value.activeEpisode?.mediaUrl?.isNotBlank() == true) {
            runCatching {
                val dur = mp.duration
                if (dur > 0) {
                    val targetMs = (dur * clamped).toInt()
                    mp.seekTo(targetMs)
                    _state.value = _state.value.copy(
                        progress = clamped,
                        currentTimeText = formatMs(targetMs.toLong())
                    )
                }
            }
        } else {
            simElapsedMs = (simDurationMs * clamped).toLong()
            _state.value = _state.value.copy(
                progress = clamped,
                currentTimeText = formatMs(simElapsedMs)
            )
        }
    }

    fun cycleSpeed() {
        val idx = speeds.indexOf(_state.value.speed)
        val next = speeds[(idx + 1) % speeds.size]
        _state.value = _state.value.copy(speed = next)
        mediaPlayer?.let { mp ->
            if (mp.isPlaying) applyMediaSpeed(mp, next)
        }
        if (ttsReady && _state.value.isPlaying && _state.value.activeEpisode?.mediaUrl.isNullOrBlank()) {
            tts?.setSpeechRate(next)
        }
    }

    private fun applyMediaSpeed(mp: MediaPlayer, speed: Float) {
        runCatching {
            val params: PlaybackParams = mp.playbackParams
            params.speed = speed
            mp.playbackParams = params
        }
    }

    private fun startMediaProgressJob() {
        stopProgressJob()
        progressJob = scope.launch(Dispatchers.Main) {
            while (true) {
                val mp = mediaPlayer ?: break
                if (!mp.isPlaying) break
                val dur = mp.duration.takeIf { it > 0 } ?: 1
                val pos = mp.currentPosition.coerceAtLeast(0)
                _state.value = _state.value.copy(
                    progress = (pos.toFloat() / dur.toFloat()).coerceIn(0f, 1f),
                    currentTimeText = formatMs(pos.toLong()),
                    totalTimeText = formatMs(dur.toLong())
                )
                delay(250L)
            }
        }
    }

    private fun startSimulatedProgressJob() {
        stopProgressJob()
        progressJob = scope.launch(Dispatchers.Main) {
            while (_state.value.isPlaying) {
                delay(250L)
                simElapsedMs += (250L * _state.value.speed).toLong()
                val frac = (simElapsedMs.toFloat() / simDurationMs.toFloat()).coerceIn(0f, 1f)
                _state.value = _state.value.copy(
                    progress = frac,
                    currentTimeText = formatMs(simElapsedMs.coerceAtMost(simDurationMs))
                )
                if (simElapsedMs >= simDurationMs) {
                    simElapsedMs = 0L
                    _state.value = _state.value.copy(isPlaying = false, progress = 1f)
                    break
                }
            }
        }
    }

    private fun stopProgressJob() {
        progressJob?.cancel()
        progressJob = null
    }

    private fun stopPlaybackInternal() {
        stopProgressJob()
        releaseMediaPlayer()
        if (ttsReady) tts?.stop()
    }

    private fun releaseMediaPlayer() {
        runCatching {
            mediaPlayer?.stop()
        }
        runCatching {
            mediaPlayer?.release()
        }
        mediaPlayer = null
    }

    private fun parseDurationMs(text: String): Long {
        val parts = text.trim().split(":")
        if (parts.size == 2) {
            val m = parts[0].toLongOrNull() ?: 0L
            val s = parts[1].toLongOrNull() ?: 0L
            return (m * 60 + s) * 1000L
        }
        return 60_000L
    }

    private fun formatMs(ms: Long): String {
        val totalSec = (ms / 1000L).coerceAtLeast(0L)
        val m = totalSec / 60L
        val s = totalSec % 60L
        return "%02d:%02d".format(m, s)
    }

    fun release() {
        stopPlaybackInternal()
        tts?.shutdown()
        tts = null
    }
}
