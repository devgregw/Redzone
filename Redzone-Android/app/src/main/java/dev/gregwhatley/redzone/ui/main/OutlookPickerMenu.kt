package dev.gregwhatley.redzone.ui.main

import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import dev.gregwhatley.redzone.service.outlook.OutlookType
import dev.gregwhatley.redzone.service.preferences.RedzonePreferences
import dev.gregwhatley.redzone.ui.core.Checked
import dev.gregwhatley.redzone.ui.core.ConnectedButtonGroup
import dev.gregwhatley.redzone.ui.core.NestedDropdownMenuItem
import dev.gregwhatley.redzone.ui.icons.air
import dev.gregwhatley.redzone.ui.icons.local_fire_department
import dev.gregwhatley.redzone.ui.icons.looks_3
import dev.gregwhatley.redzone.ui.icons.looks_one
import dev.gregwhatley.redzone.ui.icons.looks_two
import dev.gregwhatley.redzone.ui.icons.percent
import dev.gregwhatley.redzone.ui.icons.thunderstorm
import dev.gregwhatley.redzone.ui.icons.tornado
import dev.gregwhatley.redzone.ui.icons.visibility
import dev.gregwhatley.redzone.ui.icons.weather_hail
import kotlinx.coroutines.launch

@Composable
fun OutlookPickerMenu() {
    val prefs: RedzonePreferences = viewModel()
    val outlook by prefs.outlook.collectAsStateWithLifecycle()
    val scope = rememberCoroutineScope()
    
    NestedDropdownMenuItem(
        text = { Text("Outlook") },
        leadingIcon = { Icon(visibility, contentDescription = null) }
    ) {
        NestedDropdownMenuItem(
            text = { Text("Convective") },
            leadingIcon = { Checked(outlook.convective != null) { Icon(thunderstorm, contentDescription = null) } }
        ) {
            ConnectedButtonGroup("Categorical") {
                for (day in 1.rangeTo(3)) {
                    toggleButton(
                        label = "Day $day",
                        icon = { Icon(imageVector = listOf(looks_one, looks_two, looks_3)[day - 1], contentDescription = null) },
                        checked = outlook.convective?.categorical?.day == day,
                        onCheckedChange = { prefs.setOutlook(OutlookType.Convective.Categorical(day)) }
                    )
                }
            }

            HorizontalDivider()

            NestedDropdownMenuItem(
                text = { Text("Wind") },
                leadingIcon = { Checked(outlook.convective?.wind != null) { Icon(air, contentDescription = null) } }
            ) {
                for (day in 1.rangeTo(2)) {
                    DropdownMenuItem(
                        text = { Text("Day $day") },
                        leadingIcon = { Checked(outlook.convective?.wind?.day == day) },
                        onClick = { scope.launch { prefs.setOutlook(OutlookType.Convective.Wind(day)) } }
                    )
                }
            }
            NestedDropdownMenuItem(
                text = { Text("Hail") },
                leadingIcon = { Checked(outlook.convective?.hail != null) { Icon(weather_hail, contentDescription = null) } }
            ) {
                for (day in 1.rangeTo(2)) {
                    DropdownMenuItem(
                        text = { Text("Day $day") },
                        leadingIcon = { Checked(outlook.convective?.hail?.day == day) },
                        onClick = { scope.launch { prefs.setOutlook(OutlookType.Convective.Hail(day)) } }
                    )
                }
            }
            NestedDropdownMenuItem(
                text = { Text("Tornado") },
                leadingIcon = { Checked(outlook.convective?.tornado != null) { Icon(tornado, contentDescription = null) } }
            ) {
                for (day in 1.rangeTo(2)) {
                    DropdownMenuItem(
                        text = { Text("Day $day") },
                        leadingIcon = { Checked(outlook.convective?.tornado?.day == day) },
                        onClick = { scope.launch { prefs.setOutlook(OutlookType.Convective.Tornado(day)) } }
                    )
                }
            }

            HorizontalDivider()

            NestedDropdownMenuItem(
                text = { Text("Probabilistic") },
                leadingIcon = { Checked(outlook.convective?.probabilistic != null) { Icon(percent, contentDescription = null) } }
            ) {
                for (day in 3.rangeTo(8)) {
                    DropdownMenuItem(
                        text = { Text("Day $day") },
                        leadingIcon = { Checked(outlook.convective?.probabilistic?.day == day) },
                        onClick = { scope.launch { prefs.setOutlook(OutlookType.Convective.Probabilistic(day)) } }
                    )
                }
            }
        }

        NestedDropdownMenuItem(
            text = { Text("Fire") },
            leadingIcon = { Checked(outlook.convective?.fire != null) { Icon(local_fire_department, contentDescription = null) } }
        ) {
            ConnectedButtonGroup("Categorical") {
                for (day in 1.rangeTo(2)) {
                    toggleButton(
                        label = "Day $day",
                        icon = { Icon(imageVector = listOf(looks_one, looks_two)[day - 1], contentDescription = null) },
                        checked = outlook.fire?.day == day,
                        onCheckedChange = { prefs.setOutlook(OutlookType.Fire(day)) }
                    )
                }
            }
        }
    }
}
