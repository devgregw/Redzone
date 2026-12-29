package dev.gregwhatley.redzone.ui.activities

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import dev.gregwhatley.redzone.service.preferences.RedzonePreferences
import dev.gregwhatley.redzone.ui.icons.arrow_back
import dev.gregwhatley.redzone.ui.icons.drag_handle
import dev.gregwhatley.redzone.ui.icons.heart_minus
import dev.gregwhatley.redzone.ui.theme.RedzoneTheme
import kotlinx.coroutines.launch
import sh.calvin.reorderable.ReorderableColumn

class FavoritesManagerActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RedzoneTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        TopAppBar(
                            title = { Text("Favorites") },
                            navigationIcon = {
                                IconButton(
                                    onClick = { this@FavoritesManagerActivity.finish() }
                                ) {
                                    Icon(arrow_back, contentDescription = "Back")
                                }
                            }
                        )
                    }
                ) { innerPadding ->
                    val prefs: RedzonePreferences = viewModel()
                    val favorites by prefs.favorites.collectAsStateWithLifecycle()
                    val scope = rememberCoroutineScope()

                    LaunchedEffect(favorites) {
                        if (favorites.isEmpty()) {
                            this@FavoritesManagerActivity.finish()
                        }
                    }

                    ReorderableColumn(
                        modifier = Modifier.fillMaxSize().padding(innerPadding).verticalScroll(rememberScrollState()),
                        list = favorites,
                        onSettle = { fromIndex, toIndex ->
                            val copy = favorites.toMutableList().apply {
                                add(toIndex, removeAt(fromIndex))
                            }.toList()
                            scope.launch {
                                prefs.setFavorites(copy)
                            }
                        },
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) { _, item, isDragging ->
                        key(item.path) {
                            ReorderableItem {
                                val elevation by animateDpAsState(if (isDragging) 8.dp else 0.dp)
                                Surface(
                                    modifier = Modifier.padding(horizontal = 8.dp),
                                    shape = CardDefaults.elevatedShape,
                                    tonalElevation = elevation + 8.dp,
                                    shadowElevation = elevation
                                ) {
                                    Row(
                                        modifier = Modifier.padding(8.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(item.description)
                                        Spacer(modifier = Modifier.weight(1f))
                                        IconButton(
                                            onClick = {
                                                scope.launch {
                                                    prefs.removeFavorite(item)
                                                }
                                            }
                                        ) {
                                            Icon(
                                                heart_minus,
                                                contentDescription = "Remove favorite"
                                            )
                                        }
                                        IconButton(
                                            modifier = Modifier.draggableHandle(),
                                            onClick = { }) {
                                            Icon(drag_handle, contentDescription = "Reorder")
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}