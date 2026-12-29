package dev.gregwhatley.redzone.ui.activities

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.material3.BottomSheetScaffold
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberBottomSheetScaffoldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.firebase.Firebase
import com.google.firebase.appcheck.appCheck
import com.google.firebase.appcheck.debug.DebugAppCheckProviderFactory
import com.google.firebase.appcheck.playintegrity.PlayIntegrityAppCheckProviderFactory
import com.google.firebase.initialize
import com.google.maps.android.compose.rememberCameraPositionState
import dev.gregwhatley.redzone.BuildConfig
import dev.gregwhatley.redzone.service.location.LocationService
import dev.gregwhatley.redzone.service.preferences.RedzonePreferences
import dev.gregwhatley.redzone.ui.details.OutlookDetailSheet
import dev.gregwhatley.redzone.ui.icons.refresh
import dev.gregwhatley.redzone.ui.main.MainMenu
import dev.gregwhatley.redzone.ui.map.OutlookMap
import dev.gregwhatley.redzone.ui.map.rememberLocationPermission
import dev.gregwhatley.redzone.ui.theme.RedzoneTheme
import dev.gregwhatley.redzone.ui.viewmodel.OutlookViewModel
import kotlinx.coroutines.launch

val LocalLocationPermission = compositionLocalOf<Boolean> {
    false
}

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
                val prefs: RedzonePreferences = viewModel()
                val scope = rememberCoroutineScope()
                val locationPermission = rememberLocationPermission()
                val scaffoldState = rememberBottomSheetScaffoldState()
                val bottomInset =
                    WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()
                val outlook by prefs.outlook.collectAsStateWithLifecycle()
                val vm = viewModel<OutlookViewModel>()
                val response by vm.response.collectAsStateWithLifecycle()

                val mNullableOutlook by prefs.nullableOutlook.collectAsStateWithLifecycle()
                val nullableOutlook = mNullableOutlook
                if (nullableOutlook != null) {
                    LaunchedEffect(nullableOutlook) {
                        vm.fetchOutlook(outlook)
                    }
                }

                CompositionLocalProvider(LocalLocationPermission provides locationPermission) {
                    BottomSheetScaffold(
                        modifier = Modifier.fillMaxSize(),
                        scaffoldState = scaffoldState,
                        sheetPeekHeight = 48.dp + 48.dp + bottomInset,
                        topBar = {
                            TopAppBar(
                                title = { Text("Redzone") },
                                subtitle = {
                                    AnimatedContent(
                                        outlook.description,
                                        label = "outlook description"
                                    ) {
                                        Text(it)
                                    }
                                },
                                navigationIcon = {
                                    MainMenu()
                                },
                                actions = {
                                    val isLoading = response.isLoading
                                    Crossfade(isLoading, label = "refresh button") {
                                        if (!it) {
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
                                }
                            )
                        },
                        sheetContent = {
                            OutlookDetailSheet(scaffoldState, bottomInset)
                        }
                    ) { innerPadding ->
                        MapContent(innerPadding)
                    }
                }
            }
        }
    }

    @Composable
    fun MapContent(
        innerPadding: PaddingValues,
        locationService: LocationService = viewModel()
    ) {
        val cameraPositionState = rememberCameraPositionState {
            val continentalUS = LatLng(39.833333, -98.583333)
            position = CameraPosition.fromLatLngZoom(continentalUS, 2f)
        }

        val currentLocation by locationService.location.collectAsStateWithLifecycle()
        LaunchedEffect(currentLocation.isLoading) {
            currentLocation.onSuccess {
                cameraPositionState.move(CameraUpdateFactory.newLatLngZoom(
                    LatLng(it.latitude, it.longitude),
                    8f
                ))
            }
        }

        OutlookMap(innerPadding, cameraPositionState)
    }
}
