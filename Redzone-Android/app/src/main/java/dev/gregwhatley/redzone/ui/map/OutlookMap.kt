package dev.gregwhatley.redzone.ui.map

import android.util.Log
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.CameraPositionState
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.MapUiSettings
import dev.gregwhatley.redzone.service.location.LocationService
import dev.gregwhatley.redzone.service.outlook.outlookProperties
import dev.gregwhatley.redzone.service.preferences.RedzonePreferences
import dev.gregwhatley.redzone.ui.activities.LocalLocationPermission
import dev.gregwhatley.redzone.ui.map.content.OutlookMapContent
import dev.gregwhatley.redzone.ui.viewmodel.OutlookViewModel
import dev.gregwhatley.redzone.util.toPosition
import kotlinx.coroutines.launch

@Composable
fun OutlookMap(
    innerPadding: PaddingValues,
    cameraPositionState: CameraPositionState
) {
    val outlookViewModel: OutlookViewModel = viewModel()
    val locationService: LocationService = viewModel()
    val preferences: RedzonePreferences = viewModel()
    val currentLocation by locationService.location.collectAsStateWithLifecycle()
    val mapStyle by preferences.mapStyle.collectAsStateWithLifecycle()
    val outlookData by outlookViewModel.response.collectAsStateWithLifecycle()
    val scope = rememberCoroutineScope()

    GoogleMap(
        modifier = Modifier.fillMaxSize(),
        cameraPositionState = cameraPositionState,
        uiSettings = MapUiSettings(zoomControlsEnabled = false),
        properties = MapProperties(isMyLocationEnabled = LocalLocationPermission.current, mapType = mapStyle),
        locationSource = locationService,
        onMapClick = { point ->
            outlookData.onSuccess { outlookData ->
                val resolution = outlookData.resolveOutlook(point.toPosition())
                if (resolution.isNotEmpty()) {
                    resolution.forEach { [group, feature] ->
                        Log.i("Resolution", "${group.value}: ${feature.outlookProperties.title}")
                    }
                } else {
                    Log.i("Resolution", "No outlooks at tapped location")
                }
            }
        },
        onMyLocationButtonClick = {
            currentLocation.onSuccess {
                scope.launch {
                    cameraPositionState.animate(CameraUpdateFactory.newLatLngZoom(
                        LatLng(it.latitude, it.longitude),
                        8f
                    ))
                }
            }
            currentLocation.isSuccess
        },
        contentPadding = innerPadding
    ) {
        outlookData.onSuccess { data ->
            OutlookMapContent(data)
        }
    }
}
