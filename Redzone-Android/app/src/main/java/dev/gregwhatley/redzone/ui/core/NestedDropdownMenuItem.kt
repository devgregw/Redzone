package dev.gregwhatley.redzone.ui.core

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuDefaults
import androidx.compose.material3.MenuItemColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import dev.gregwhatley.redzone.ui.icons.single_arrow

val LocalElevation = compositionLocalOf { 4.dp }

@Composable
fun NestedDropdownMenuItem(
    text: @Composable (() -> Unit),
    modifier: Modifier = Modifier,
    leadingIcon: @Composable (() -> Unit)? = null,
    trailingIcon: @Composable (() -> Unit) = { Icon(single_arrow, contentDescription = null) },
    enabled: Boolean = true,
    colors: MenuItemColors = MenuDefaults.itemColors(),
    contentPadding: PaddingValues = MenuDefaults.DropdownMenuItemContentPadding,
    interactionSource: MutableInteractionSource? = null,
    content: @Composable (ColumnScope.(onDismissRequest: () -> Unit) -> Unit)
) {
    Box {
        val elevation = LocalElevation.current
        var expanded by remember { mutableStateOf(false) }

        DropdownMenuItem(
            onClick = { expanded = true },
            text = text,
            modifier = modifier,
            leadingIcon = leadingIcon,
            trailingIcon = trailingIcon,
            enabled = enabled,
            colors = colors,
            contentPadding = contentPadding,
            interactionSource = interactionSource
        )

        DropdownMenu(
            expanded,
            onDismissRequest = { expanded = false },
            containerColor = MaterialTheme.colorScheme.surface,
            offset = DpOffset(8.dp, 0.dp),
            shadowElevation = elevation,
            tonalElevation = elevation
        ) {
            CompositionLocalProvider(LocalElevation provides elevation + 4.dp) {
                content { expanded = false }
            }
        }
    }
}
