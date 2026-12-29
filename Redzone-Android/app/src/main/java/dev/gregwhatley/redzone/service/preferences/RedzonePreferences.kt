package dev.gregwhatley.redzone.service.preferences

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.platform.LocalContext
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.google.maps.android.compose.MapType
import dev.gregwhatley.redzone.service.outlook.OutlookType
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.mapNotNull

data class RedzonePreferences(private val context: Context) {
    companion object {
        val current: RedzonePreferences
            @Composable
            get() = RedzonePreferences(LocalContext.current)

        private val Context.dataStore by preferencesDataStore("Redzone")
        private val OUTLOOK_KEY = stringPreferencesKey("outlook")
        private val FAVORITES_KEY = stringPreferencesKey("favorites")
        private val MAP_STYLE_KEY = intPreferencesKey("map_style")
    }

    private val outlookFlow: Flow<OutlookType> = context.dataStore.data.mapNotNull { prefs -> prefs[OUTLOOK_KEY]?.let { OutlookType.fromPath(it) } }
    val nullableOutlook
        @Composable
        get() = outlookFlow.collectAsState(null)
    val outlook
        @Composable
        get() = outlookFlow.collectAsState(OutlookType.default)

    private val favoritesFlow: Flow<List<OutlookType>> = context.dataStore.data.mapNotNull { prefs ->
        prefs[FAVORITES_KEY]?.split(",")?.mapNotNull { OutlookType.fromPath(it) }
    }
    val favorites
        @Composable
        get() = favoritesFlow.collectAsState(emptyList())

    private val mapStyleFlow: Flow<MapType> = context.dataStore.data.mapNotNull { prefs ->
        prefs[MAP_STYLE_KEY]?.let { MapType.entries[it] }
    }
    val mapStyle
        @Composable
        get() = mapStyleFlow.collectAsState(MapType.NORMAL)

    suspend fun setOutlook(newValue: OutlookType) {
        context.dataStore.edit { prefs ->
            prefs[OUTLOOK_KEY] = newValue.path
        }
    }

    suspend fun setFavorites(newValue: List<OutlookType>) {
        context.dataStore.edit { prefs ->
            prefs[FAVORITES_KEY] = newValue.joinToString(",") { it.path }
        }
    }

    suspend fun addFavorite(newItem: OutlookType) {
        context.dataStore.edit { prefs ->
            val copy = (prefs[FAVORITES_KEY]?.split(",")?.mapNotNull { OutlookType.fromPath(it) } ?: emptyList()).toMutableList()
            copy.add(newItem)
            prefs[FAVORITES_KEY] = copy.joinToString(",") { it.path }
        }
    }

    suspend fun removeFavorite(item: OutlookType) {
        context.dataStore.edit { prefs ->
            val copy = (prefs[FAVORITES_KEY]?.split(",")?.mapNotNull { OutlookType.fromPath(it) } ?: emptyList()).toMutableList()
            copy.remove(item)
            prefs[FAVORITES_KEY] = copy.joinToString(",") { it.path }
        }
    }

    suspend fun setMapStyle(newValue: MapType) {
        context.dataStore.edit { prefs ->
            prefs[MAP_STYLE_KEY] = newValue.value
        }
    }
}