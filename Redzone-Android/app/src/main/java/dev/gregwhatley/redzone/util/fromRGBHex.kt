package dev.gregwhatley.redzone.util

import androidx.compose.ui.graphics.Color

fun Color.Companion.fromRGBHex(hex: String): Color {
    val components = hex.dropWhile { it == '#' }.chunked(2) { it.toString().toInt(16) }
    return Color(components[0], components[1], components[2])
}