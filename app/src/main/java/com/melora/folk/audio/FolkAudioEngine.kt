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
import java.util.concurrent.atomic.AtomicLong
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.pow
import kotlin.math.sin
import kotlin.math.tanh
import kotlin.random.Random

/**
 * 44.1 kHz acoustic physical-modeling synthesizer for live-sounding Indian & Tamil Nadu folk music.
 * Models:
 *  - Parai Isai: taut calfskin frame drum + bamboo kucchi snap + authentic Adavu rhythms & flam rolls
 *  - Villupattu: Karplus-Strong plucked bowstring + brass bell jingles + hollow clay Kudam + Udukkai
 *  - Gaana: warm detuned harmonium free-reed chords + Chennai dholak groove + brass talam cymbals
 *  - Nadaswaram & Thavil: expressive double-reed with South Indian gamaka glides + Thavil barrel drum
 *  - Ektara / Dotara / Plucked: real Karplus-Strong woody string resonator
 *  - Sarangi / Bowed: warm vibrato bowed harmonic body
 * Includes multi-tap courtyard ambience reverb and smooth analog tanh limiting.
 */
class FolkAudioEngine {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private val generation = AtomicLong(0L)
    private val previewGeneration = AtomicLong(0L)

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
    private val sampleRate = 44100

    fun playTrack(track: FolkTrack, startSec: Int = 0, onTrackFinished: () -> Unit = {}) {
        stopInternal()
        val myGen = generation.incrementAndGet()
        currentTrack = track
        _currentPositionSec.value = startSec.coerceIn(0, track.durationSec)
        _isPlaying.value = true

        playbackJob = scope.launch {
            runLiveAcousticLoop(track, myGen)
        }

        timerJob = scope.launch {
            while (isActive && _isPlaying.value && generation.get() == myGen) {
                delay(1000L)
                if (generation.get() != myGen || !_isPlaying.value) break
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
        stopInternal()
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
        val myPrevGen = previewGeneration.incrementAndGet()
        releaseTrack(previewAudioTrack)
        previewAudioTrack = null
        _previewingInstrumentId.value = instrument.id

        previewJob = scope.launch {
            val durationSamples = (sampleRate * 3.8).toInt()
            val pcm = renderPreviewPcm(
                scale = instrument.demoScale,
                bpm = instrument.demoBpm,
                voiceType = instrument.voiceType,
                numSamples = durationSamples
            )
            if (previewGeneration.get() != myPrevGen) return@launch
            val track = buildAudioTrack(pcm.size * 2, AudioTrack.MODE_STATIC)
            previewAudioTrack = track
            try {
                track.write(pcm, 0, pcm.size)
                track.play()
                delay(3850L)
            } catch (_: Exception) {
            } finally {
                releaseTrack(track)
                if (previewAudioTrack === track) previewAudioTrack = null
                if (previewGeneration.get() == myPrevGen) {
                    _previewingInstrumentId.value = null
                }
            }
        }
    }

    fun release() {
        stopInternal()
        previewGeneration.incrementAndGet()
        previewJob?.cancel()
        previewJob = null
        releaseTrack(previewAudioTrack)
        previewAudioTrack = null
        _previewingInstrumentId.value = null
    }

    private fun stopInternal() {
        generation.incrementAndGet()
        _isPlaying.value = false
        playbackJob?.cancel()
        playbackJob = null
        timerJob?.cancel()
        timerJob = null
        val t = activeAudioTrack
        activeAudioTrack = null
        releaseTrack(t)
    }

    /** Lightweight Karplus-Strong physical string resonator. */
    private class PluckedStringVoice(private val sr: Int) {
        private var buffer = FloatArray(1024)
        private var length = 256
        private var idx = 0
        private var prev = 0f
        private var damping = 0.994f

        fun pluck(freqHz: Double, brightness: Double = 0.85, decay: Float = 0.994f) {
            val targetLen = (sr / freqHz.coerceIn(55.0, 1400.0)).toInt().coerceIn(24, 1020)
            length = targetLen
            damping = decay
            idx = 0
            prev = 0f
            val rng = Random(System.nanoTime())
            var lastExc = 0f
            for (i in 0 until length) {
                val raw = (rng.nextFloat() * 2f - 1f)
                // Warm body excitation with subtle woody pick profile
                val pick = sin(PI * i / length).toFloat()
                val shaped = raw * brightness.toFloat() + lastExc * (1f - brightness.toFloat())
                buffer[i] = (shaped * 0.72f + pick * 0.28f) * 0.9f
                lastExc = shaped
            }
        }

        fun nextSample(): Float {
            if (length <= 2) return 0f
            val cur = buffer[idx]
            val nextIdx = (idx + 1) % length
            val nxt = buffer[nextIdx]
            val filtered = (cur * 0.52f + nxt * 0.48f) * damping
            buffer[idx] = filtered
            val out = (cur + prev) * 0.5f
            prev = cur
            idx = nextIdx
            return out
        }
    }

    /** Multi-tap courtyard ambience delay buffer for realistic live room bloom. */
    private class CourtyardReverb(sr: Int) {
        private val size = sr / 2 // 500ms circular buffer
        private val buf = FloatArray(size)
        private var pos = 0
        private val tap1 = (sr * 0.053).toInt()
        private val tap2 = (sr * 0.091).toInt()
        private val tap3 = (sr * 0.143).toInt()
        private val tap4 = (sr * 0.217).toInt()
        private var lp = 0f

        fun process(input: Float, wetness: Float = 0.22f): Float {
            val r1 = buf[(pos - tap1 + size) % size]
            val r2 = buf[(pos - tap2 + size) % size]
            val r3 = buf[(pos - tap3 + size) % size]
            val r4 = buf[(pos - tap4 + size) % size]
            val wetRaw = (r1 * 0.42f + r2 * 0.30f + r3 * 0.19f + r4 * 0.11f)
            // Soft low-pass air absorption
            lp = lp * 0.45f + wetRaw * 0.55f
            buf[pos] = input + lp * 0.28f
            pos = (pos + 1) % size
            return input * (1f - wetness * 0.3f) + lp * wetness
        }
    }

    /** Subtle drum membrane transient state so strikes overlap naturally with smooth decay. */
    private class DrumHit(
        val ageOffsetSamples: Double,
        val basePitch: Double,
        val dropHz: Double,
        val decayRate: Double,
        val gain: Double,
        val snapGain: Double,
        val rimFreq: Double = 0.0
    )

    private fun runLiveAcousticLoop(track: FolkTrack, myGen: Long) {
        val minBuf = AudioTrack.getMinBufferSize(
            sampleRate,
            AudioFormat.CHANNEL_OUT_MONO,
            AudioFormat.ENCODING_PCM_16BIT
        ).coerceAtLeast(8192)

        val audioTrack = buildAudioTrack(minBuf * 2, AudioTrack.MODE_STREAM)
        activeAudioTrack = audioTrack

        try {
            audioTrack.play()
        } catch (_: Exception) {
            return
        }

        val chunkFrames = 2048
        val pcmBuffer = ShortArray(chunkFrames)
        val reverb = CourtyardReverb(sampleRate)
        val melodyString = PluckedStringVoice(sampleRate)
        val droneString = PluckedStringVoice(sampleRate)
        val rng = Random(42)

        val scale = track.raga
        val root = scale.droneRootHz
        val melody = track.melodyPattern.ifEmpty { listOf(0, 2, 3, 4, 2, 0) }
        val stepDurationSec = (60.0 / track.bpm.coerceIn(60, 165)) / 4.0 // 16th-note resolution!
        val stepsPerBar = 16

        var globalSample = 0L
        var lastStep = -1
        var lastBar = -1
        var curFreq = root
        var targetFreq = root
        var melPhase = 0.0
        var reedPhase2 = 0.0
        var dronePhase = 0.0
        var bellAgeSec = 10.0
        var bellStrength = 0.0
        var activeDrumHits = mutableListOf<DrumHit>()
        var melEnvAge = 0.0
        var chordRoot = root

        while (scope.isActive && _isPlaying.value && generation.get() == myGen) {
            for (i in 0 until chunkFrames) {
                val t = globalSample.toDouble() / sampleRate
                val stepFloat = t / stepDurationSec
                val step = stepFloat.toInt()
                val stepInBar = step % stepsPerBar
                val bar = step / stepsPerBar

                if (step != lastStep) {
                    lastStep = step
                    if (bar != lastBar) {
                        lastBar = bar
                        // Subtle drone pluck on every bar start (Tanpura / Villu / Ektara feel)
                        val dronePitch = if (bar % 2 == 0) root * 0.5 else root * 0.74915
                        droneString.pluck(dronePitch, brightness = 0.55, decay = 0.9985f)
                        chordRoot = if (bar % 4 == 2) root * 1.12246 else if (bar % 4 == 3) root * 0.8909 else root
                    }

                    // Trigger melodic note every 2 or 4 16th-note steps for expressive phrasing
                    val triggerMel = when (track.voiceType) {
                        "parai" -> stepInBar == 0 || stepInBar == 6 || stepInBar == 12
                        "villu" -> stepInBar % 4 == 0 || stepInBar == 10 || stepInBar == 14
                        "bhangra" -> stepInBar % 2 == 0 || stepInBar == 3 || stepInBar == 11
                        "boliyan" -> stepInBar % 2 == 0 && stepInBar != 14
                        "punjab_folk" -> stepInBar % 2 == 0 && (stepInBar != 6)
                        "gaana" -> stepInBar % 2 == 0 && (stepInBar != 6 && stepInBar != 14)
                        "nadaswaram", "wind" -> stepInBar % 4 == 0 || stepInBar == 6 || stepInBar == 10 || stepInBar == 14
                        else -> stepInBar % 2 == 0 && rng.nextFloat() < 0.85f
                    }
                    if (triggerMel) {
                        val noteSlot = (step / 2) + (bar % 2)
                        val deg = melody[noteSlot % melody.size]
                        val semi = scale.intervalsSemitones[deg % scale.intervalsSemitones.size]
                        targetFreq = root * 2.0.pow(semi / 12.0)
                        if (track.voiceType == "plucked" || track.voiceType == "villu" || track.voiceType == "bhangra") {
                            val brightness = when (track.voiceType) {
                                "bhangra" -> 0.94
                                "villu" -> 0.88
                                else -> 0.72
                            }
                            val decay = when (track.voiceType) {
                                "bhangra" -> 0.992f
                                "villu" -> 0.9955f
                                else -> 0.9945f
                            }
                            val octaveMul = when (track.voiceType) {
                                "villu" -> 0.5
                                "bhangra" -> 2.0
                                else -> 1.0
                            }
                            melodyString.pluck(targetFreq * octaveMul, brightness, decay)
                        }
                        melEnvAge = 0.0
                    }

                    // Trigger authentic regional percussion hits!
                    schedulePercussionStep(
                        track.voiceType, stepInBar, bar, t, activeDrumHits,
                        onBell = { str ->
                            bellAgeSec = 0.0
                            bellStrength = str
                        }
                    )

                    // Trim old drum hits
                    if (activeDrumHits.size > 24) {
                        activeDrumHits = activeDrumHits.filter { (t - it.ageOffsetSamples) < 0.55 }.toMutableList()
                    }
                }

                // Smooth South Indian gamaka portamento glide
                val glideSpeed = when (track.voiceType) {
                    "nadaswaram" -> 0.0045
                    "punjab_folk", "boliyan" -> 0.0075
                    "bowed" -> 0.0038
                    "gaana" -> 0.0065
                    else -> 0.02
                }
                curFreq += (targetFreq - curFreq) * glideSpeed
                melEnvAge += 1.0 / sampleRate
                bellAgeSec += 1.0 / sampleRate

                // 1. Acoustic Drone (Tanpura / Ektara body)
                val tanpura = droneString.nextSample() * 0.24
                dronePhase += 2.0 * PI * (root * 0.5) / sampleRate
                val warmRootPad = (sin(dronePhase) * 0.07 + sin(dronePhase * 1.4983) * 0.04)

                // 2. Lead Instrument Synthesis
                val lead = when (track.voiceType) {
                    "parai" -> {
                        // Subtle folk wind/chant call accent behind dominant Parai drums
                        val callEnv = exp(-melEnvAge * 4.5)
                        melPhase += 2.0 * PI * curFreq / sampleRate
                        (sin(melPhase) * 0.5 + sin(melPhase * 2.0) * 0.2) * callEnv * 0.09
                    }
                    "villu" -> {
                        // Karplus-Strong resonant bowstring + gentle vocal narrative reed
                        val bowString = melodyString.nextSample() * 0.42
                        melPhase += 2.0 * PI * curFreq / sampleRate
                        val hum = sin(melPhase) * exp(-melEnvAge * 3.0) * 0.14
                        bowString + hum
                    }
                    "bhangra" -> {
                        val tumbi = melodyString.nextSample() * 0.52
                        val algozaVib = 1.0 + 0.0045 * sin(2.0 * PI * 5.8 * t)
                        melPhase += 2.0 * PI * curFreq * algozaVib / sampleRate
                        val env = (melEnvAge / 0.018).coerceIn(0.0, 1.0) * exp(-melEnvAge * 2.6)
                        val algozaAccent = (sin(melPhase) * 0.5 + sin(melPhase * 2.0) * 0.18) * env * 0.13
                        tumbi + algozaAccent
                    }
                    "boliyan", "punjab_folk" -> {
                        val vib = 1.0 + 0.0055 * sin(2.0 * PI * 5.6 * t)
                        melPhase += 2.0 * PI * curFreq * vib / sampleRate
                        reedPhase2 += 2.0 * PI * (root * 1.0) / sampleRate
                        val melodyFlute = (sin(melPhase) * 0.52 + sin(melPhase * 2.0) * 0.22 + sin(melPhase * 3.0) * 0.07)
                        val droneFlute = (sin(reedPhase2) * 0.18 + sin(reedPhase2 * 2.0) * 0.06)
                        val breath = (rng.nextDouble() * 2.0 - 1.0) * exp(-melEnvAge * 24.0) * 0.09
                        val env = (melEnvAge / 0.022).coerceIn(0.0, 1.0) * exp(-melEnvAge * 1.8)
                        (melodyFlute + breath) * env * 0.30 + droneFlute * 0.22
                    }
                    "gaana" -> {
                        // Warm detuned Harmonium free-reed chord + expressive vocal line
                        val vib = 1.0 + 0.004 * sin(2.0 * PI * 5.6 * t)
                        melPhase += 2.0 * PI * curFreq * vib / sampleRate
                        reedPhase2 += 2.0 * PI * curFreq * 1.003 * vib / sampleRate
                        val reed = (sin(melPhase) + sin(reedPhase2)) * 0.25 +
                            sin(melPhase * 2.0) * 0.16 + sin(melPhase * 3.0) * 0.09
                        val env = (melEnvAge / 0.025).coerceIn(0.0, 1.0) * exp(-melEnvAge * 2.4)
                        val harmPad = (sin(2.0 * PI * chordRoot * 0.5 * t) +
                            sin(2.0 * PI * chordRoot * 0.6299 * t) * 0.7 +
                            sin(2.0 * PI * chordRoot * 0.7491 * t) * 0.6) * 0.055
                        reed * env * 0.28 + harmPad
                    }
                    "nadaswaram", "wind" -> {
                        // Expressive double-reed acoustic model with gamaka vibrato & breath noise
                        val vibDepth = if (melEnvAge > 0.08) 0.007 else 0.002
                        val vib = 1.0 + vibDepth * sin(2.0 * PI * 5.4 * t)
                        melPhase += 2.0 * PI * curFreq * vib / sampleRate
                        val formant = sin(melPhase) * 0.45 +
                            sin(melPhase * 2.0) * 0.34 +
                            sin(melPhase * 3.0) * 0.26 +
                            sin(melPhase * 4.0) * 0.12 +
                            sin(melPhase * 5.0) * 0.08
                        val breath = (rng.nextDouble() * 2.0 - 1.0) * exp(-melEnvAge * 28.0) * 0.14
                        val env = (melEnvAge / 0.028).coerceIn(0.0, 1.0) * exp(-melEnvAge * 1.35)
                        (formant + breath) * env * 0.27
                    }
                    "bowed" -> {
                        // Warm Sarangi/Kamayacha bowed harmonics
                        val vib = 1.0 + 0.0055 * sin(2.0 * PI * 5.0 * t)
                        melPhase += 2.0 * PI * curFreq * vib / sampleRate
                        val body = sin(melPhase) * 0.48 +
                            sin(melPhase * 2.0) * 0.30 +
                            sin(melPhase * 3.0) * 0.16 +
                            sin(melPhase * 4.0) * 0.08
                        val rosin = (rng.nextDouble() * 2.0 - 1.0) * 0.03
                        val env = (melEnvAge / 0.07).coerceIn(0.0, 1.0) * exp(-melEnvAge * 1.2)
                        (body + rosin) * env * 0.28
                    }
                    else -> {
                        // Authentic Karplus-Strong plucked string (Ektara / Dotara / Tambura)
                        melodyString.nextSample() * 0.56
                    }
                }

                // 3. Brass Bells (Villu bow bells / Talam cymbals)
                var bells = 0.0
                if (bellAgeSec < 0.45 && bellStrength > 0.0) {
                    val bEnv = exp(-bellAgeSec * 9.5) * bellStrength
                    bells = (
                        sin(2.0 * PI * 1480.0 * bellAgeSec) * 0.35 +
                            sin(2.0 * PI * 2760.0 * bellAgeSec) * 0.32 +
                            sin(2.0 * PI * 4080.0 * bellAgeSec) * 0.20 +
                            sin(2.0 * PI * 5420.0 * bellAgeSec) * 0.12
                        ) * bEnv * 0.16
                }

                // 4. Overlapping Acoustic Percussion Membrane + Stick Snap
                var drums = 0.0
                for (h in activeDrumHits) {
                    val age = t - h.ageOffsetSamples
                    if (age >= 0.0 && age < 0.42) {
                        val p = h.basePitch + h.dropHz * exp(-age * 28.0)
                        val body = sin(2.0 * PI * p * age) * exp(-age * h.decayRate)
                        val rim = if (h.rimFreq > 0.0) {
                            sin(2.0 * PI * h.rimFreq * age) * exp(-age * h.decayRate * 1.8) * 0.38
                        } else 0.0
                        val snap = (rng.nextDouble() * 2.0 - 1.0) * exp(-age * 68.0) * h.snapGain
                        drums += (body + rim) * h.gain + snap
                    }
                }

                val dry = (tanpura + warmRootPad + lead + bells + drums).toFloat()
                val wet = when (track.voiceType) {
                    "parai" -> 0.20f
                    "villu" -> 0.28f
                    "nadaswaram" -> 0.30f
                    else -> 0.24f
                }
                val reverbed = reverb.process(dry, wetness = wet)
                // Analog-style soft tanh limiter prevents speaker clipping!
                val limited = tanh(reverbed * 1.15f).toFloat()
                pcmBuffer[i] = (limited * 26000f).toInt().coerceIn(-32767, 32767).toShort()
                globalSample++
            }

            if (generation.get() != myGen || !_isPlaying.value) break
            try {
                audioTrack.write(pcmBuffer, 0, pcmBuffer.size)
            } catch (_: Exception) {
                break
            }
        }

        if (activeAudioTrack === audioTrack) activeAudioTrack = null
        releaseTrack(audioTrack)
    }

    private fun schedulePercussionStep(
        voiceType: String,
        step: Int,
        bar: Int,
        t: Double,
        hits: MutableList<DrumHit>,
        onBell: (Double) -> Unit
    ) {
        when (voiceType) {
            "parai" -> {
                // Authentic Tamil Parai Isai Adavu pattern with energetic double-stick rolls!
                when (step) {
                    0 -> hits.add(DrumHit(t, 92.0, 95.0, 11.0, 0.56, 0.18, rimFreq = 260.0))
                    2 -> hits.add(DrumHit(t, 168.0, 48.0, 19.0, 0.34, 0.26, rimFreq = 420.0))
                    4 -> hits.add(DrumHit(t, 96.0, 88.0, 12.0, 0.48, 0.16, rimFreq = 265.0))
                    6 -> hits.add(DrumHit(t, 182.0, 52.0, 22.0, 0.36, 0.28, rimFreq = 435.0))
                    7 -> hits.add(DrumHit(t, 155.0, 42.0, 24.0, 0.28, 0.20, rimFreq = 390.0))
                    8 -> hits.add(DrumHit(t, 88.0, 102.0, 10.5, 0.58, 0.20, rimFreq = 250.0))
                    10 -> hits.add(DrumHit(t, 174.0, 50.0, 20.0, 0.36, 0.26, rimFreq = 430.0))
                    12 -> hits.add(DrumHit(t, 96.0, 92.0, 12.0, 0.50, 0.16, rimFreq = 270.0))
                    13 -> if (bar % 2 == 1) hits.add(DrumHit(t, 195.0, 40.0, 28.0, 0.32, 0.24, rimFreq = 460.0))
                    14 -> hits.add(DrumHit(t, 180.0, 55.0, 20.0, 0.40, 0.28, rimFreq = 440.0))
                    15 -> if (bar % 4 == 3) hits.add(DrumHit(t, 205.0, 50.0, 26.0, 0.38, 0.30, rimFreq = 470.0))
                }
                if (step == 0 || step == 8) onBell(0.45)
            }

            "villu" -> {
                // Hollow earthen Kudam bass + pitch-bent Udukkai + shimmering brass bow bells!
                when (step) {
                    0 -> {
                        hits.add(DrumHit(t, 76.0, 42.0, 9.5, 0.44, 0.06, rimFreq = 165.0))
                        onBell(0.95)
                    }
                    4 -> {
                        hits.add(DrumHit(t, 165.0, 62.0, 18.0, 0.28, 0.14, rimFreq = 320.0))
                        onBell(0.55)
                    }
                    6 -> hits.add(DrumHit(t, 192.0, 48.0, 20.0, 0.22, 0.10))
                    8 -> {
                        hits.add(DrumHit(t, 80.0, 38.0, 10.0, 0.38, 0.05, rimFreq = 172.0))
                        onBell(0.85)
                    }
                    10 -> hits.add(DrumHit(t, 152.0, 45.0, 16.0, 0.24, 0.12))
                    12 -> {
                        hits.add(DrumHit(t, 178.0, 58.0, 19.0, 0.30, 0.15))
                        onBell(0.75)
                    }
                    14 -> hits.add(DrumHit(t, 198.0, 40.0, 22.0, 0.22, 0.12))
                }
            }

            "bhangra" -> {
                when (step) {
                    0 -> {
                        hits.add(DrumHit(t, 72.0, 62.0, 9.0, 0.62, 0.12, rimFreq = 165.0))
                        hits.add(DrumHit(t, 224.0, 52.0, 22.0, 0.32, 0.26, rimFreq = 460.0))
                    }
                    3 -> hits.add(DrumHit(t, 232.0, 48.0, 24.0, 0.34, 0.24))
                    4 -> {
                        hits.add(DrumHit(t, 82.0, 54.0, 11.0, 0.46, 0.10))
                        onBell(0.75)
                    }
                    6 -> hits.add(DrumHit(t, 238.0, 45.0, 22.0, 0.38, 0.28, rimFreq = 470.0))
                    8 -> {
                        hits.add(DrumHit(t, 74.0, 66.0, 9.2, 0.60, 0.14, rimFreq = 170.0))
                        hits.add(DrumHit(t, 226.0, 50.0, 22.0, 0.30, 0.24))
                    }
                    11 -> hits.add(DrumHit(t, 234.0, 46.0, 24.0, 0.34, 0.24))
                    12 -> {
                        hits.add(DrumHit(t, 80.0, 52.0, 11.5, 0.48, 0.10))
                        onBell(0.85)
                    }
                    14 -> hits.add(DrumHit(t, 242.0, 52.0, 22.0, 0.38, 0.28, rimFreq = 480.0))
                    15 -> if (bar % 2 == 1) hits.add(DrumHit(t, 212.0, 40.0, 26.0, 0.30, 0.24))
                }
            }

            "boliyan" -> {
                when (step) {
                    0 -> hits.add(DrumHit(t, 84.0, 58.0, 10.5, 0.48, 0.08, rimFreq = 200.0))
                    3 -> {
                        hits.add(DrumHit(t, 280.0, 35.0, 32.0, 0.16, 0.32))
                        onBell(0.50)
                    }
                    4 -> hits.add(DrumHit(t, 162.0, 42.0, 18.0, 0.34, 0.16))
                    6 -> hits.add(DrumHit(t, 305.0, 30.0, 34.0, 0.18, 0.34))
                    8 -> hits.add(DrumHit(t, 86.0, 54.0, 11.0, 0.44, 0.08))
                    11 -> {
                        hits.add(DrumHit(t, 285.0, 32.0, 32.0, 0.16, 0.30))
                        onBell(0.55)
                    }
                    12 -> hits.add(DrumHit(t, 168.0, 46.0, 18.0, 0.36, 0.18))
                    14 -> hits.add(DrumHit(t, 312.0, 28.0, 36.0, 0.20, 0.36))
                }
            }

            "punjab_folk" -> {
                when (step) {
                    0 -> hits.add(DrumHit(t, 86.0, 52.0, 10.5, 0.42, 0.07))
                    4 -> {
                        hits.add(DrumHit(t, 168.0, 40.0, 19.0, 0.28, 0.15))
                        onBell(0.45)
                    }
                    6 -> hits.add(DrumHit(t, 196.0, 36.0, 22.0, 0.22, 0.14))
                    8 -> hits.add(DrumHit(t, 88.0, 48.0, 11.0, 0.38, 0.07))
                    12 -> {
                        hits.add(DrumHit(t, 174.0, 44.0, 18.0, 0.30, 0.16))
                        onBell(0.55)
                    }
                    14 -> hits.add(DrumHit(t, 210.0, 38.0, 22.0, 0.24, 0.16))
                }
            }

            "gaana" -> {
                // Punchy Chennai Dholak + Frame Drum + Brass Talam
                when (step) {
                    0 -> hits.add(DrumHit(t, 84.0, 74.0, 10.5, 0.48, 0.10, rimFreq = 210.0))
                    3 -> hits.add(DrumHit(t, 210.0, 42.0, 24.0, 0.28, 0.20, rimFreq = 450.0))
                    4 -> {
                        hits.add(DrumHit(t, 148.0, 46.0, 18.0, 0.34, 0.16, rimFreq = 340.0))
                        onBell(0.60)
                    }
                    6 -> hits.add(DrumHit(t, 92.0, 62.0, 13.0, 0.36, 0.08))
                    8 -> hits.add(DrumHit(t, 86.0, 72.0, 11.0, 0.46, 0.12, rimFreq = 215.0))
                    10 -> hits.add(DrumHit(t, 216.0, 40.0, 24.0, 0.26, 0.18, rimFreq = 460.0))
                    12 -> {
                        hits.add(DrumHit(t, 152.0, 48.0, 17.0, 0.36, 0.18, rimFreq = 350.0))
                        onBell(0.70)
                    }
                    14 -> hits.add(DrumHit(t, 200.0, 44.0, 22.0, 0.28, 0.20))
                }
            }

            "nadaswaram" -> {
                // Resonant Thavil barrel drum + bright Ilathalam bronze cymbals
                when (step) {
                    0 -> {
                        hits.add(DrumHit(t, 82.0, 64.0, 9.5, 0.42, 0.09, rimFreq = 195.0))
                        onBell(0.80)
                    }
                    4 -> hits.add(DrumHit(t, 188.0, 52.0, 20.0, 0.30, 0.22, rimFreq = 410.0))
                    6 -> hits.add(DrumHit(t, 92.0, 52.0, 12.0, 0.26, 0.08))
                    8 -> {
                        hits.add(DrumHit(t, 84.0, 62.0, 10.0, 0.40, 0.10, rimFreq = 200.0))
                        onBell(0.75)
                    }
                    11 -> hits.add(DrumHit(t, 196.0, 48.0, 22.0, 0.28, 0.20))
                    12 -> {
                        hits.add(DrumHit(t, 158.0, 50.0, 17.0, 0.34, 0.18))
                        onBell(0.65)
                    }
                    14 -> hits.add(DrumHit(t, 204.0, 42.0, 24.0, 0.28, 0.22))
                }
            }

            else -> {
                // Classic Dholak / Tabla accompaniment
                when (step) {
                    0 -> hits.add(DrumHit(t, 84.0, 56.0, 10.5, 0.34, 0.07))
                    4 -> hits.add(DrumHit(t, 156.0, 36.0, 18.0, 0.22, 0.11))
                    8 -> hits.add(DrumHit(t, 90.0, 48.0, 12.0, 0.30, 0.06))
                    12 -> hits.add(DrumHit(t, 174.0, 42.0, 20.0, 0.24, 0.12))
                }
                if (step == 0 || step == 8) onBell(0.35)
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
        val reverb = CourtyardReverb(sampleRate)
        val plucked = PluckedStringVoice(sampleRate)
        val rng = Random(7)
        val root = scale.droneRootHz
        val stepSec = (60.0 / bpm.coerceIn(72, 140)) / 4.0
        val notes = listOf(0, 2, 3, 4, 5, 4, 3, 2, 0)
        var lastStep = -1
        var melAge = 0.0
        var phase = 0.0
        var curFreq = root
        var tgtFreq = root
        val hits = mutableListOf<DrumHit>()
        var bellAge = 10.0
        var bellStr = 0.0

        for (i in 0 until numSamples) {
            val t = i.toDouble() / sampleRate
            val fadeIn = (i / (sampleRate * 0.03)).coerceIn(0.0, 1.0)
            val fadeOut = ((numSamples - i) / (sampleRate * 0.4)).coerceIn(0.0, 1.0)
            val step = (t / stepSec).toInt()
            if (step != lastStep) {
                lastStep = step
                val stepInBar = step % 16
                if (voiceType == "percussion" || voiceType == "parai") {
                    schedulePercussionStep("parai", stepInBar, step / 16, t, hits) { s ->
                        bellAge = 0.0
                        bellStr = s
                    }
                } else if (voiceType == "villu") {
                    schedulePercussionStep("villu", stepInBar, step / 16, t, hits) { s ->
                        bellAge = 0.0
                        bellStr = s
                    }
                    if (stepInBar % 4 == 0) {
                        val deg = notes[(step / 4) % notes.size]
                        val semi = scale.intervalsSemitones[deg % scale.intervalsSemitones.size]
                        tgtFreq = root * 2.0.pow(semi / 12.0)
                        plucked.pluck(tgtFreq * 0.5, 0.88, 0.995f)
                        melAge = 0.0
                    }
                } else if (stepInBar % 4 == 0 || stepInBar == 10) {
                    val deg = notes[(step / 2) % notes.size]
                    val semi = scale.intervalsSemitones[deg % scale.intervalsSemitones.size]
                    tgtFreq = root * 2.0.pow(semi / 12.0)
                    plucked.pluck(tgtFreq, 0.78, 0.994f)
                    melAge = 0.0
                }
            }

            curFreq += (tgtFreq - curFreq) * 0.005
            melAge += 1.0 / sampleRate
            bellAge += 1.0 / sampleRate

            val sample = when (voiceType) {
                "percussion", "parai" -> {
                    var d = 0.0
                    for (h in hits) {
                        val age = t - h.ageOffsetSamples
                        if (age >= 0.0 && age < 0.42) {
                            val p = h.basePitch + h.dropHz * exp(-age * 28.0)
                            d += sin(2.0 * PI * p * age) * exp(-age * h.decayRate) * h.gain
                            if (h.rimFreq > 0.0) d += sin(2.0 * PI * h.rimFreq * age) * exp(-age * h.decayRate * 1.8) * 0.22
                            d += (rng.nextDouble() * 2.0 - 1.0) * exp(-age * 68.0) * h.snapGain
                        }
                    }
                    d
                }
                "villu" -> {
                    val str = plucked.nextSample() * 0.55
                    var b = 0.0
                    if (bellAge < 0.45 && bellStr > 0.0) {
                        b = (sin(2.0 * PI * 1480.0 * bellAge) * 0.4 + sin(2.0 * PI * 2760.0 * bellAge) * 0.3) *
                            exp(-bellAge * 9.5) * bellStr * 0.22
                    }
                    var d = 0.0
                    for (h in hits) {
                        val age = t - h.ageOffsetSamples
                        if (age >= 0.0 && age < 0.38) {
                            val p = h.basePitch + h.dropHz * exp(-age * 24.0)
                            d += sin(2.0 * PI * p * age) * exp(-age * h.decayRate) * h.gain * 0.7
                        }
                    }
                    str + b + d
                }
                "wind", "nadaswaram" -> {
                    val vib = 1.0 + 0.006 * sin(2.0 * PI * 5.4 * t)
                    phase += 2.0 * PI * curFreq * vib / sampleRate
                    val env = (melAge / 0.025).coerceIn(0.0, 1.0) * exp(-melAge * 1.4)
                    val drone = sin(2.0 * PI * root * 0.5 * t) * 0.14
                    drone + (sin(phase) * 0.45 + sin(phase * 2.0) * 0.32 + sin(phase * 3.0) * 0.22) * env * 0.42
                }
                "bowed" -> {
                    val vib = 1.0 + 0.005 * sin(2.0 * PI * 5.0 * t)
                    phase += 2.0 * PI * curFreq * vib / sampleRate
                    val env = (melAge / 0.07).coerceIn(0.0, 1.0) * exp(-melAge * 1.2)
                    sin(2.0 * PI * root * 0.5 * t) * 0.12 +
                        (sin(phase) * 0.5 + sin(phase * 2.0) * 0.28 + sin(phase * 3.0) * 0.16) * env * 0.42
                }
                else -> plucked.nextSample() * 0.65 + sin(2.0 * PI * root * 0.5 * t) * 0.12
            }

            val wet = reverb.process((sample * fadeIn * fadeOut).toFloat(), wetness = 0.24f)
            val limited = tanh(wet * 1.15f).toFloat()
            pcm[i] = (limited * 26000f).toInt().coerceIn(-32767, 32767).toShort()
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
