package com.melora.folk.audio

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import com.melora.folk.model.FolkInstrument
import com.melora.folk.model.FolkTrack
import com.melora.folk.model.RagaScale
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.pow
import kotlin.math.sin
import kotlin.random.Random

/**
 * Built-in Indian folk sound synthesizer using Android AudioTrack.
 * Generates pleasant tanpura drone, modal folk melodies (plucked, bowed, or reed),
 * and soft dholak/thavil rhythmic pulses with zero external audio dependencies.
 */
class FolkAudioEngine {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private var playbackJob: Job? = null
    private var timerJob: Job? = null
    private var previewJob: Job? = null
    private var activeAudioTrack: AudioTrack? = null
    private var previewAudioTrack: AudioTrack? = null

    private val _isPlaying = MutableStateFlow(false)
    val isPlaying: StateFlow<Boolean> = _isPlaying.asStateFlow()

    private val _currentPositionSec = MutableStateFlow(0)
    val currentPositionSec: StateFlow<Int> = _currentPositionSec.asStateFlow()

    private val _previewingInstrumentId = MutableStateFlow<String?>(null)
    val previewingInstrumentId: StateFlow<String?> = _previewingInstrumentId.asStateFlow()

    private var currentTrack: FolkTrack? = null
    private val sampleRate = 22050

    fun playTrack(track: FolkTrack, startSec: Int = 0, onTrackFinished: () -> Unit = {}) {
        stopInternal()
        currentTrack = track
        _currentPositionSec.value = startSec.coerceIn(0, track.durationSec)
        _isPlaying.value = true

        playbackJob = scope.launch {
            runTrackSynthLoop(track)
        }

        timerJob = scope.launch {
            while (isActive && _isPlaying.value) {
                delay(1000L)
                val next = _currentPositionSec.value + 1
                if (next >= track.durationSec) {
                    _currentPositionSec.value = 0
                    onTrackFinished()
                    break
                } else {
                    _currentPositionSec.value = next
                }
            }
        }
    }

    fun pause() {
        _isPlaying.value = false
        playbackJob?.cancel()
        playbackJob = null
        timerJob?.cancel()
        timerJob = null
        releaseTrack(activeAudioTrack)
        activeAudioTrack = null
    }

    fun resume(onTrackFinished: () -> Unit = {}) {
        val track = currentTrack ?: return
        playTrack(track, _currentPositionSec.value, onTrackFinished)
    }

    fun seekTo(seconds: Int) {
        val track = currentTrack ?: return
        _currentPositionSec.value = seconds.coerceIn(0, track.durationSec)
    }

    fun previewInstrument(instrument: FolkInstrument) {
        previewJob?.cancel()
        releaseTrack(previewAudioTrack)
        previewAudioTrack = null
        _previewingInstrumentId.value = instrument.id

        previewJob = scope.launch {
            val durationSamples = (sampleRate * 3.2).toInt()
            val pcm = renderPreviewPcm(
                scale = instrument.demoScale,
                bpm = instrument.demoBpm,
                voiceType = instrument.voiceType,
                numSamples = durationSamples
            )
            val track = buildAudioTrack(pcm.size * 2, AudioTrack.MODE_STATIC)
            previewAudioTrack = track
            try {
                track.write(pcm, 0, pcm.size)
                track.play()
                delay(3250L)
            } catch (_: Exception) {
            } finally {
                releaseTrack(track)
                if (previewAudioTrack === track) previewAudioTrack = null
                if (_previewingInstrumentId.value == instrument.id) {
                    _previewingInstrumentId.value = null
                }
            }
        }
    }

    fun release() {
        stopInternal()
        previewJob?.cancel()
        previewJob = null
        releaseTrack(previewAudioTrack)
        previewAudioTrack = null
        _previewingInstrumentId.value = null
    }

    private fun stopInternal() {
        _isPlaying.value = false
        playbackJob?.cancel()
        playbackJob = null
        timerJob?.cancel()
        timerJob = null
        releaseTrack(activeAudioTrack)
        activeAudioTrack = null
    }

    private fun runTrackSynthLoop(track: FolkTrack) {
        val minBuf = AudioTrack.getMinBufferSize(
            sampleRate,
            AudioFormat.CHANNEL_OUT_MONO,
            AudioFormat.ENCODING_PCM_16BIT
        ).coerceAtLeast(4096)

        val audioTrack = buildAudioTrack(minBuf * 2, AudioTrack.MODE_STREAM)
        activeAudioTrack = audioTrack

        try {
            audioTrack.play()
        } catch (_: Exception) {
            return
        }

        val beatDurationSec = 60.0 / track.bpm.coerceIn(60, 160)
        val chunkFrames = sampleRate / 10 // 100ms chunks for responsive pause
        val buffer = ShortArray(chunkFrames)

        var globalSample = 0L
        val scale = track.raga
        val melody = track.melodyPattern.ifEmpty { listOf(0, 2, 3, 4, 2, 0) }
        val accents = track.tala.accents
        val beatsPerCycle = track.tala.beats

        while (scope.isActive && _isPlaying.value) {
            for (i in 0 until chunkFrames) {
                val t = globalSample.toDouble() / sampleRate
                val beatPos = t / beatDurationSec
                val beatIndex = beatPos.toInt()
                val beatFrac = beatPos - beatIndex
                val cycleBeat = beatIndex % beatsPerCycle

                // Soft tanpura drone (Sa + Pa + Sa octave)
                val root = scale.droneRootHz
                val pa = root * 1.4983
                val drone = (
                    sin(2.0 * PI * root * 0.5 * t) * 0.14 +
                        sin(2.0 * PI * pa * 0.5 * t) * 0.08 +
                        sin(2.0 * PI * root * t) * 0.05
                    ) * (0.85 + 0.15 * sin(2.0 * PI * 0.25 * t))

                // Melody voice (changes note every beat or half-beat)
                val noteSlot = (beatPos * 1.0).toInt()
                val noteIdx = melody[noteSlot % melody.size]
                val semitone = scale.intervalsSemitones[noteIdx % scale.intervalsSemitones.size]
                val freq = root * 2.0.pow(semitone / 12.0)
                val noteEnv = when (track.voiceType) {
                    "bowed" -> {
                        val attack = (beatFrac / 0.18).coerceIn(0.0, 1.0)
                        val release = ((1.0 - beatFrac) / 0.25).coerceIn(0.0, 1.0)
                        attack * release * 0.9
                    }
                    "wind" -> {
                        val attack = (beatFrac / 0.10).coerceIn(0.0, 1.0)
                        val release = ((1.0 - beatFrac) / 0.18).coerceIn(0.0, 1.0)
                        attack * release * 0.85
                    }
                    else -> exp(-beatFrac * 3.8)
                }
                val vibrato = if (track.voiceType != "plucked") 1.0 + 0.005 * sin(2.0 * PI * 5.2 * t) else 1.0
                val melodyRaw = when (track.voiceType) {
                    "wind" -> sin(2.0 * PI * freq * vibrato * t) + 0.30 * sin(2.0 * PI * freq * 2.0 * vibrato * t)
                    "bowed" -> sin(2.0 * PI * freq * vibrato * t) + 0.40 * sin(2.0 * PI * freq * 2.0 * vibrato * t) + 0.18 * sin(2.0 * PI * freq * 3.0 * t)
                    else -> sin(2.0 * PI * freq * t) + 0.35 * sin(2.0 * PI * freq * 2.0 * t) + 0.12 * sin(2.0 * PI * freq * 3.0 * t)
                }
                val melodyVoice = melodyRaw * noteEnv * 0.24

                // Soft dholak / percussion layer
                val isStrong = accents.contains(cycleBeat)
                val isFirst = cycleBeat == 0
                val drumEnv = exp(-beatFrac * if (isFirst) 12.0 else 18.0)
                val drumPitch = if (isFirst) 92.0 + 48.0 * exp(-beatFrac * 22.0) else if (isStrong) 145.0 else 235.0
                val drumTone = sin(2.0 * PI * drumPitch * t) * drumEnv * (if (isFirst) 0.24 else if (isStrong) 0.15 else 0.08)
                val crispTap = if (cycleBeat % 2 == 1) (Random.nextDouble() * 2.0 - 1.0) * exp(-beatFrac * 35.0) * 0.04 else 0.0

                val mixed = (drone + melodyVoice + drumTone + crispTap).coerceIn(-0.92, 0.92)
                buffer[i] = (mixed * 19500).toInt().toShort()
                globalSample++
            }

            try {
                audioTrack.write(buffer, 0, buffer.size)
            } catch (_: Exception) {
                break
            }
        }
    }

    private fun renderPreviewPcm(
        scale: RagaScale,
        bpm: Int,
        voiceType: String,
        numSamples: Int
    ): ShortArray {
        val pcm = ShortArray(numSamples)
        val beatSec = 60.0 / bpm.coerceIn(70, 140)
        val notes = listOf(0, 2, 3, 4, 5, 4, 2, 0)
        val root = scale.droneRootHz

        for (i in 0 until numSamples) {
            val t = i.toDouble() / sampleRate
            val fadeOut = ((numSamples - i) / (sampleRate * 0.35)).coerceIn(0.0, 1.0)
            val fadeIn = (i / (sampleRate * 0.04)).coerceIn(0.0, 1.0)
            val beatPos = t / (beatSec * 0.72)
            val beatIdx = beatPos.toInt()
            val beatFrac = beatPos - beatIdx

            val sample = if (voiceType == "percussion") {
                val env = exp(-beatFrac * 14.0)
                val pitch = when (beatIdx % 4) {
                    0 -> 88.0 + 70.0 * exp(-beatFrac * 24.0)
                    1 -> 215.0 + 35.0 * exp(-beatFrac * 18.0)
                    2 -> 142.0 + 40.0 * exp(-beatFrac * 20.0)
                    else -> 270.0
                }
                val tone = sin(2.0 * PI * pitch * t) * env * 0.65
                val snap = (Random.nextDouble() * 2.0 - 1.0) * exp(-beatFrac * 42.0) * 0.14
                tone + snap
            } else {
                val idx = notes[beatIdx % notes.size]
                val semi = scale.intervalsSemitones[idx % scale.intervalsSemitones.size]
                val freq = root * 2.0.pow(semi / 12.0)
                val env = when (voiceType) {
                    "bowed" -> (beatFrac / 0.15).coerceIn(0.0, 1.0) * ((1.0 - beatFrac) / 0.2).coerceIn(0.0, 1.0)
                    "wind" -> (beatFrac / 0.08).coerceIn(0.0, 1.0) * ((1.0 - beatFrac) / 0.15).coerceIn(0.0, 1.0)
                    else -> exp(-beatFrac * 3.4)
                }
                val vib = if (voiceType != "plucked") 1.0 + 0.006 * sin(2.0 * PI * 5.5 * t) else 1.0
                val drone = sin(2.0 * PI * root * 0.5 * t) * 0.15 + sin(2.0 * PI * root * 0.749 * t) * 0.08
                val voice = (
                    sin(2.0 * PI * freq * vib * t) +
                        0.36 * sin(2.0 * PI * freq * 2.0 * vib * t) +
                        0.12 * sin(2.0 * PI * freq * 3.0 * t)
                    ) * env * 0.42
                drone + voice
            }

            pcm[i] = ((sample * fadeIn * fadeOut).coerceIn(-0.95, 0.95) * 24000).toInt().toShort()
        }
        return pcm
    }

    private fun buildAudioTrack(bufferSizeBytes: Int, mode: Int): AudioTrack {
        return AudioTrack.Builder()
            .setAudioAttributes(
                AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_MEDIA)
                    .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                    .build()
            )
            .setAudioFormat(
                AudioFormat.Builder()
                    .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                    .setSampleRate(sampleRate)
                    .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                    .build()
            )
            .setBufferSizeInBytes(bufferSizeBytes)
            .setTransferMode(mode)
            .build()
    }

    private fun releaseTrack(track: AudioTrack?) {
        if (track == null) return
        try {
            track.pause()
            track.flush()
            track.release()
        } catch (_: Exception) {
        }
    }
}
