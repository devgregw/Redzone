package dev.gregwhatley.redzone.ui.main

import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.google.maps.android.compose.MapType
import dev.gregwhatley.redzone.service.preferences.RedzonePreferences
import dev.gregwhatley.redzone.ui.core.ConnectedButtonGroup
import dev.gregwhatley.redzone.ui.icons.map
import dev.gregwhatley.redzone.ui.icons.public

@Composable
fun MapStylePicker() {
    val prefs: RedzonePreferences = viewModel()
    val mapStyle by prefs.mapStyle.collectAsStateWithLifecycle()

    ConnectedButtonGroup("Map Style") {
        toggleButton(
            label = "Standard",
            icon = { Icon(map, contentDescription = null) },
            checked = mapStyle == MapType.NORMAL,
            onCheckedChange = { prefs.setMapStyle(MapType.NORMAL) }
        )
        toggleButton(
            label = "Satellite",
            icon = { Icon(public, contentDescription = null) },
            checked = mapStyle == MapType.HYBRID,
            onCheckedChange = { prefs.setMapStyle(MapType.HYBRID) }
        )
    }
}