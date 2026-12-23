package com.bignerdranch.android.beatbox

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

data class Sound(val name: String, val assetPath: String)

interface AudioEngine {
    fun play(sound: Sound, playbackRate: Float)
}

class FakeAudioEngine : AudioEngine {
    val playedHistory = mutableListOf<Pair<Sound, Float>>()
    override fun play(sound: Sound, playbackRate: Float) {
        playedHistory.add(sound to playbackRate)
    }
}

class SoundViewModel(private val audioEngine: AudioEngine) {
    var sound: Sound? = null
    var playbackRate: Float = 1.0f

    val title: String?
        get() = sound?.name

    fun onButtonClicked() {
        sound?.let { audioEngine.play(it, playbackRate) }
    }
}

/**
 * Модуль 7 (BNR гл. 20; O'Reilly гл. 14): Модульные тесты (JUnit 4) с использованием
 * Fake-реализации аудиодвижка (FakeAudioEngine) для проверки MVVM без эмулятора.
 */
class SoundViewModelTest {
    private lateinit var fakeAudio: FakeAudioEngine
    private lateinit var sound: Sound
    private lateinit var subject: SoundViewModel

    @Before
    fun setUp() {
        fakeAudio = FakeAudioEngine()
        sound = Sound(name = "65_cjipie", assetPath = "sample_sounds/65_cjipie.wav")
        subject = SoundViewModel(fakeAudio).apply {
            this.sound = this@SoundViewModelTest.sound
        }
    }

    @Test
    fun exposesSoundNameAsTitle() {
        assertEquals(sound.name, subject.title)
    }

    @Test
    fun callsAudioEnginePlayWithCurrentRateOnButtonClicked() {
        subject.playbackRate = 1.5f
        subject.onButtonClicked()

        assertEquals(1, fakeAudio.playedHistory.size)
        assertTrue(fakeAudio.playedHistory.contains(sound to 1.5f))
    }
}
