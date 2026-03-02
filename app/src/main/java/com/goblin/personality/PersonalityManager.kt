package com.goblin.personality

import android.content.Context
import com.goblin.data.model.GoblinMode
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class PersonalityManager(context: Context) {
    private val _mode = MutableStateFlow(GoblinMode.FRIEND)
    val mode: StateFlow<GoblinMode> = _mode

    private val _temperature = MutableStateFlow(0.7f)
    val temperature: StateFlow<Float> = _temperature

    fun setMode(mode: GoblinMode) {
        _mode.value = mode
    }

    fun setTemperature(value: Float) {
        _temperature.value = value.coerceIn(0.1f, 1.5f)
    }
}
