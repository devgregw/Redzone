package dev.gregwhatley.redzone.ui.theme

import androidx.compose.ui.graphics.Color

sealed class RedzoneColor {
    companion object {
        val GeneralThunderstorm = Color(0xFFC1E9C1)
        val Marginal = Color(0xFF66A366)
        val Slight = Color(0xFFFFE066)
        val Enhanced = Color(0xFFFFA366)
        val Moderate = Color(0xFFE06666)
        val High = Color(0xFFEE99EE)


        val ElevWindRH = Color(0xFFE68A00)
        val CritWindRH = Color(0xFFCC0000)
        val IsoDryT = Color(0xFF824A19)
        val SctDryT = Color(0xFF44087D)
    }
}