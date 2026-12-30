package dev.gregwhatley.redzone.service.preferences

import android.app.Application
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.application
import androidx.lifecycle.viewModelScope
import com.google.maps.android.compose.MapType
import dev.gregwhatley.redzone.service.outlook.OutlookType
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.WhileSubscribed
import kotlinx.coroutines.flow.mapNotNull
import kotlinx.coroutines.flow.stateIn
import kotlin.time.Duration.Companion.seconds

class RedzonePreferences(application: Application): AndroidViewModel(application) {
    companion object {
        private val Application.dataStore by preferencesDataStore("Redzone")
        private val OUTLOOK_KEY = stringPreferencesKey("outlook")
        private val FAVORITES_KEY = stringPreferencesKey("favorites")
        private val MAP_STYLE_KEY = intPreferencesKey("map_style")
    }

    private val outlookFlow = application.dataStore.data.mapNotNull { prefs -> prefs[OUTLOOK_KEY]?.let { OutlookType.fromPath(it) } }
    val nullableOutlook = outlookFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5.seconds),
        initialValue = null
    )
    val outlook = outlookFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5.seconds),
        initialValue = OutlookType.default
    )

    private val favoritesFlow = application.dataStore.data.mapNotNull { prefs ->
        prefs[FAVORITES_KEY]?.split(",")?.mapNotNull { OutlookType.fromPath(it) }
    }
    val favorites = favoritesFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5.seconds),
        initialValue = emptyList()
    )

    private val mapStyleFlow = application.dataStore.data.mapNotNull { prefs ->
        prefs[MAP_STYLE_KEY]?.let { MapType.entries[it] }
    }
    val mapStyle = mapStyleFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5.seconds),
        initialValue = MapType.NORMAL
    )

    suspend fun setOutlook(newValue: OutlookType) {
        application.dataStore.edit { prefs ->
            prefs[OUTLOOK_KEY] = newValue.path
        }
    }

    suspend fun setFavorites(newValue: List<OutlookType>) {
        application.dataStore.edit { prefs ->
            prefs[FAVORITES_KEY] = newValue.joinToString(",") { it.path }
        }
    }

    suspend fun addFavorite(newItem: OutlookType) {
        application.dataStore.edit { prefs ->
            val copy = (prefs[FAVORITES_KEY]?.split(",")?.mapNotNull { OutlookType.fromPath(it) } ?: emptyList()).toMutableList()
            copy.add(newItem)
            prefs[FAVORITES_KEY] = copy.joinToString(",") { it.path }
        }
    }

    suspend fun removeFavorite(item: OutlookType) {
        application.dataStore.edit { prefs ->
            val copy = (prefs[FAVORITES_KEY]?.split(",")?.mapNotNull { OutlookType.fromPath(it) } ?: emptyList()).toMutableList()
            copy.remove(item)
            prefs[FAVORITES_KEY] = copy.joinToString(",") { it.path }
        }
    }

    suspend fun setMapStyle(newValue: MapType) {
        application.dataStore.edit { prefs ->
            prefs[MAP_STYLE_KEY] = newValue.value
        }
    }
}