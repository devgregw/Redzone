package dev.gregwhatley.redzone.ui.map

import android.Manifest
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberMultiplePermissionsState

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun rememberLocationPermission(): Boolean {
    val state = rememberMultiplePermissionsState(
        listOf(
            Manifest.permission.ACCESS_COARSE_LOCATION,
            Manifest.permission.ACCESS_FINE_LOCATION
        )
    )

    LaunchedEffect(state) {
        val anyPermissionGranted = state.permissions.any { it.status.isGranted }
        if (!anyPermissionGranted && state.shouldShowRationale) {
            // Rationale
        } else {
            state.launchMultiplePermissionRequest()
        }
    }

    return state.permissions.any { it.status.isGranted }
}