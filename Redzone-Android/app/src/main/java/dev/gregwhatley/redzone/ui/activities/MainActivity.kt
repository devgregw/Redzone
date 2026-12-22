package dev.gregwhatley.redzone.ui.activities

import android.Manifest
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BottomSheetScaffold
import androidx.compose.material3.BottomSheetScaffoldState
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberBottomSheetScaffoldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusProperties
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberMultiplePermissionsState
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.firebase.Firebase
import com.google.firebase.appcheck.appCheck
import com.google.firebase.appcheck.debug.DebugAppCheckProviderFactory
import com.google.firebase.appcheck.playintegrity.PlayIntegrityAppCheckProviderFactory
import com.google.firebase.initialize
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.Polygon
import com.google.maps.android.compose.rememberCameraPositionState
import dev.gregwhatley.redzone.BuildConfig
import dev.gregwhatley.redzone.service.preferences.RedzonePreferences
import dev.gregwhatley.redzone.ui.icons.refresh
import dev.gregwhatley.redzone.ui.main.MainMenu
import dev.gregwhatley.redzone.ui.outlook.RiskHeaderConfiguration
import dev.gregwhatley.redzone.ui.outlook.RiskHeaderCore
import dev.gregwhatley.redzone.ui.theme.RedzoneTheme
import dev.gregwhatley.redzone.ui.viewmodel.OutlookViewModel
import dev.gregwhatley.redzone.util.isNull
import io.github.elcolto.geokjson.geojson.MultiPolygon
import io.github.elcolto.geokjson.geojson.Position
import kotlinx.coroutines.launch

@OptIn(ExperimentalPermissionsApi::class, ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        Firebase.initialize(context = this)
        Firebase.appCheck.installAppCheckProviderFactory(
            if (BuildConfig.DEBUG) DebugAppCheckProviderFactory.getInstance() else PlayIntegrityAppCheckProviderFactory.getInstance(),
        )

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RedzoneTheme {
                val scope = rememberCoroutineScope()
                val scaffoldState = rememberBottomSheetScaffoldState()
                val bottomInset = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()
                val outlook by RedzonePreferences.current.outlook
                val vm = viewModel<OutlookViewModel>()

                val response by vm.response.collectAsState()

                LaunchedEffect(outlook) {
                    Log.i("Redzone", "Fetching ${outlook.description} ${outlook.path}")
                    vm.fetchOutlook(outlook)
                }

                BottomSheetScaffold(
                    modifier = Modifier.fillMaxSize(),
                    scaffoldState = scaffoldState,
                    sheetPeekHeight = 48.dp + 48.dp + bottomInset,
                    topBar = {
                        TopAppBar(
                            title = { Text("Redzone") },
                            subtitle = { Text(outlook.description) },
                            navigationIcon = {
                                MainMenu()
                            },
                            actions = {
                                val isLoading = response.getOrNull().isNull
                                if (isLoading) {
                                    IconButton(
                                        onClick = {
                                            scope.launch {
                                                vm.fetchOutlook(outlook)
                                            }
                                        }
                                    ) {
                                        Icon(refresh, contentDescription = "Refresh")
                                    }
                                } else {
                                    LoadingIndicator()
                                }
                            }
                        )
                    },
                    sheetContent = {
                        SheetContent(scaffoldState, bottomInset)
                    }
                ) { innerPadding ->
                    MapContent(innerPadding, vm)
                }
            }
        }
    }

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

    @Composable
    fun MapContent(innerPadding: PaddingValues, viewModel: OutlookViewModel) {
        val locationGranted = rememberLocationPermission()
        val mapStyle by RedzonePreferences.current.mapStyle
        val singapore = LatLng(1.35, 103.87)
        val cameraPositionState = rememberCameraPositionState {
            position = CameraPosition.fromLatLngZoom(singapore, 10f)
        }
        val response by viewModel.response.collectAsState()

        GoogleMap(
            modifier = Modifier.fillMaxSize(),
            cameraPositionState = cameraPositionState,
            properties = MapProperties(isMyLocationEnabled = locationGranted, mapType = mapStyle),
            contentPadding = innerPadding
        ) {
            response.takeSuccess {
                if (!isNull) {
                    groups.entries.forEach { group ->
                        group.value.features.forEach { feature ->
                            (feature.geometry as? MultiPolygon)?.let { multiPolygon ->
                                multiPolygon.polygons.forEach { polygon ->
                                    val main = polygon.coordinates.firstOrNull()
                                    val holes = polygon.coordinates.drop(1)
                                    if (!main.isNull) {
                                        Polygon(
                                            points = main.map { it.toLatLng() },
                                            holes = holes.map { pg -> pg.map { it.toLatLng() } }
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Composable
    fun SheetContent(scaffoldState: BottomSheetScaffoldState, bottomInset: Dp) {
        val scope = rememberCoroutineScope()

        Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp).padding(bottom = bottomInset)) {
            Box(
                modifier = Modifier.fillMaxWidth().height(48.dp).clickable {
                    scope.launch {
                        if (scaffoldState.bottomSheetState.currentValue == SheetValue.PartiallyExpanded)
                            scaffoldState.bottomSheetState.expand()
                        else
                            scaffoldState.bottomSheetState.partialExpand()
                    }
                },
                contentAlignment = Alignment.Center
            ) {
                RiskHeaderCore(RiskHeaderConfiguration.LocationServicesDisabled())
            }
            HorizontalDivider(Modifier.padding(vertical = bottomInset))
            Text("Sheet content")

            Button(
                modifier =
                    Modifier
                        .padding(bottom = 64.dp)
                        .focusProperties {
                            // Make sure the button is not keyboard focusable when it's offscreen.
                            canFocus =
                                scaffoldState.bottomSheetState.currentValue == SheetValue.Expanded
                        },
                onClick = { },
            ) {
                Text("Click to collapse sheet")
            }
        }
    }
}

inline fun <T> Result<T>.takeSuccess(operation: T.() -> Unit) {
    onSuccess {
        it.operation()
    }
}

fun Position.toLatLng() = LatLng(latitude, longitude)
