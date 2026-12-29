package dev.gregwhatley.redzone.util

fun <K, V, R> Map<K, V>.mapValuesNotNull(operation: (V) -> R?) =
    mapNotNull { [key, value] -> operation(value)?.let { key to it } }.toMap()