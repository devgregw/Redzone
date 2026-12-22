package dev.gregwhatley.redzone.ui.core

import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import dev.gregwhatley.redzone.ui.icons.check

@Composable
fun Checked(`if`: Boolean, `else`: (@Composable () -> Unit)? = null) =
    if(`if`) Icon(check, contentDescription = null) else `else`?.invoke()