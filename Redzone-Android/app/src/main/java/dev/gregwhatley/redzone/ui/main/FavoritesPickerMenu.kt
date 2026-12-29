package dev.gregwhatley.redzone.ui.main

import android.content.Intent
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import dev.gregwhatley.redzone.service.preferences.RedzonePreferences
import dev.gregwhatley.redzone.ui.activities.FavoritesManagerActivity
import dev.gregwhatley.redzone.ui.core.Checked
import dev.gregwhatley.redzone.ui.core.NestedDropdownMenuItem
import dev.gregwhatley.redzone.ui.icons.favorite
import dev.gregwhatley.redzone.ui.icons.format_list_bulleted
import dev.gregwhatley.redzone.ui.icons.heart_minus
import dev.gregwhatley.redzone.ui.icons.heart_plus
import dev.gregwhatley.redzone.ui.icons.single_arrow
import kotlinx.coroutines.launch

@Composable
fun FavoritesPickerMenu() {
    val prefs: RedzonePreferences = viewModel()
    val favorites by prefs.favorites.collectAsStateWithLifecycle()
    val outlook by prefs.outlook.collectAsStateWithLifecycle()
    val scope = rememberCoroutineScope()
    val ctx = LocalContext.current

    NestedDropdownMenuItem(
        text = { Text("Favorites") },
        leadingIcon = { Icon(favorite, contentDescription = null) },
        trailingIcon = { Icon(single_arrow, contentDescription = null) }
    ) {
        if (favorites.isEmpty()) {
            DropdownMenuItem(
                text = { Text("No favorites yet") },
                enabled = false,
                onClick = { }
            )
        } else {
            for (favorite in favorites) {
                DropdownMenuItem(
                    text = { Text(favorite.description) },
                    leadingIcon = { Checked(outlook == favorite) },
                    onClick = {
                        scope.launch {
                            prefs.setOutlook(favorite)
                        }
                    }
                )
            }
        }
        HorizontalDivider()
        if (favorites.contains(outlook)) {
            DropdownMenuItem(
                text = { Text(outlook.description) },
                leadingIcon = { Icon(heart_minus, contentDescription = null) },
                onClick = {
                    scope.launch {
                        prefs.removeFavorite(outlook)
                    }
                }
            )
        } else {
            DropdownMenuItem(
                text = { Text(outlook.description) },
                leadingIcon = { Icon(heart_plus, contentDescription = null) },
                onClick = {
                    scope.launch {
                        prefs.addFavorite(outlook)
                    }
                }
            )
        }

        if (favorites.isNotEmpty()) {
            DropdownMenuItem(
                text = { Text("Manage favorites") },
                leadingIcon = { Icon(format_list_bulleted, contentDescription = null) },
                onClick = {
                    ctx.startActivity(Intent(ctx, FavoritesManagerActivity::class.java))
                }
            )
        }
    }
}