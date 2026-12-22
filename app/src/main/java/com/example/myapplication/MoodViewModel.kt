package com.example.myapplication

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

/** Зберігає стан вкладки «Настрій»; переживає поворот екрана та перехід між вкладками. */
class MoodViewModel : ViewModel() {
    private val moods = listOf("Спокійний", "Радісний", "Натхненний", "Втомлений")
    private var index = 0

    var mood by mutableStateOf(moods[index])
        private set

    fun nextMood() {
        index = (index + 1) % moods.size
        mood = moods[index]
    }
}
