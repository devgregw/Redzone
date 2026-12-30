package dev.gregwhatley.redzone.ui.details

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BottomSheetScaffoldState
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusProperties
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import dev.gregwhatley.redzone.service.location.LocationService
import dev.gregwhatley.redzone.service.outlook.OutlookResponse
import dev.gregwhatley.redzone.service.outlook.OutlookType
import dev.gregwhatley.redzone.service.outlook.outlookProperties
import dev.gregwhatley.redzone.service.preferences.RedzonePreferences
import dev.gregwhatley.redzone.ui.activities.LocalLocationPermission
import dev.gregwhatley.redzone.ui.viewmodel.OutlookViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OutlookDetailSheet(scaffoldState: BottomSheetScaffoldState, bottomInset: Dp) {
    val scope = rememberCoroutineScope()
    val outlookViewModel: OutlookViewModel = viewModel()
    val locationService: LocationService = viewModel()
    val prefs: RedzonePreferences = viewModel()
    val locationPermission = LocalLocationPermission.current
    val response by outlookViewModel.response.collectAsStateWithLifecycle()
    val location by locationService.location.collectAsStateWithLifecycle()
    val outlookType by prefs.outlook.collectAsStateWithLifecycle()

    val configuration: RiskHeaderConfiguration by remember {
        derivedStateOf {
            response.on(
                success = {
                    val lastKnownLocation = location.getOrNull()
                    if (locationPermission && lastKnownLocation != null) {
                        val resolution = it.resolveOutlook(lastKnownLocation)
                        if (resolution.isEmpty()) {
                            RiskHeaderConfiguration.NoRiskForecast()
                        } else {
                            when (outlookType) {
                                is OutlookType.Convective -> {
                                    val convectivePrimary = resolution[OutlookResponse.GroupIdentifier.convectivePrimary]!!
                                    val convectiveCIG = resolution[OutlookResponse.GroupIdentifier.convectiveCIG]
                                    RiskHeaderConfiguration.ConvectiveForecast(convectivePrimary.outlookProperties.strokeColor, convectivePrimary.outlookProperties.title, convectiveCIG?.outlookProperties?.severity?.cigLevel)
                                }
                                is OutlookType.Fire -> {
                                    val windRh = resolution[OutlookResponse.GroupIdentifier.fireWindRH]
                                    val dryTs = resolution[OutlookResponse.GroupIdentifier.fireDryTs]
                                    if (windRh != null) {
                                        RiskHeaderConfiguration.FireForecast(windRh.outlookProperties.strokeColor, dryTs?.outlookProperties?.strokeColor, windRh.outlookProperties.title)
                                    } else if (dryTs != null) {
                                        RiskHeaderConfiguration.FireForecast(null, dryTs.outlookProperties.strokeColor, dryTs.outlookProperties.title)
                                    } else {
                                        RiskHeaderConfiguration.NoRiskForecast()
                                    }
                                }
                            }

                        }
                    } else {
                        RiskHeaderConfiguration.LocationServicesDisabled()
                    }
                },
                failure = {
                    RiskHeaderConfiguration.Error(it.message ?: "Failed to load outlook data")
                },
                loading = {
                    RiskHeaderConfiguration.Loading()
                }
            )
        }
    }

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
            RiskHeaderCore(configuration)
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