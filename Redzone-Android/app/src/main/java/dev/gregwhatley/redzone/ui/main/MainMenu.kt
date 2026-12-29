package dev.gregwhatley.redzone.ui.main

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import dev.gregwhatley.redzone.service.preferences.RedzonePreferences
import dev.gregwhatley.redzone.ui.core.LocalElevation
import dev.gregwhatley.redzone.ui.icons.menu
import dev.gregwhatley.redzone.ui.icons.question_mark

@Composable
fun MainMenu() {
    Box {
        var rootDropdownExpanded by remember { mutableStateOf(false) }
        val elevation = LocalElevation.current
        val prefs: RedzonePreferences = viewModel()
        val outlook by prefs.outlook.collectAsStateWithLifecycle()

        LaunchedEffect(outlook) {
            rootDropdownExpanded = false
        }

        IconButton(
            onClick = {
                rootDropdownExpanded = true
            }
        ) {
            Icon(menu, contentDescription = "Menu")
        }
        DropdownMenu(
            expanded = rootDropdownExpanded,
            onDismissRequest = { rootDropdownExpanded = false },
            containerColor = MaterialTheme.colorScheme.surface,
            offset = DpOffset(8.dp, 0.dp),
            tonalElevation = elevation,
            shadowElevation = elevation
        ) {
            OutlookPickerMenu()
            FavoritesPickerMenu()

            HorizontalDivider()

            MapStylePicker()

            HorizontalDivider()

            DropdownMenuItem(
                text = { Text("About") },
                leadingIcon = { Icon(question_mark, contentDescription = null) },
                onClick = { }
            )
        }
    }
}