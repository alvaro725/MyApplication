package com.example.myapplication

import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.graphics.Color

object LedSystem {

    var autoMode = mutableStateOf(true)
    var isOn = mutableStateOf(false)
    var brightness = mutableStateOf(100f)
    var color = mutableStateOf(Color.White)
    var currentLux = mutableStateOf(450f)
    var threshold = mutableStateOf(500f)

    fun updateAuto() {
        if (autoMode.value) {
            val dark = currentLux.value < threshold.value
            isOn.value = dark
            brightness.value = if (dark) 100f else 0f
        }
    }

    fun manualSet(state: Boolean) {
        autoMode.value = false
        isOn.value = state
    }

    fun setColor(c: Color) {
        color.value = c
    }
}
