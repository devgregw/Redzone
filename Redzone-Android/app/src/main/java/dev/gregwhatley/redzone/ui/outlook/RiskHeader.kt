package dev.gregwhatley.redzone.ui.outlook

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dev.gregwhatley.redzone.ui.icons.location_on
import dev.gregwhatley.redzone.R
import dev.gregwhatley.redzone.ui.icons.location_off
import dev.gregwhatley.redzone.ui.icons.radio_button_checked
import dev.gregwhatley.redzone.ui.theme.RedzoneColor

@Composable private fun LocationIcon(tint: Color = colorResource(R.color.apple_blue)) {
    val infiniteTransition = rememberInfiniteTransition("location indicator")
    val opacity by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 0.5f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "opacity"
    )
    Icon(location_on, modifier = Modifier.alpha(opacity), contentDescription = "", tint = tint)
}

sealed class RiskHeaderConfiguration private constructor(open val label: String, val leadingIcon: @Composable () -> Unit, val trailingIcon: (@Composable () -> Unit)? = null) {
    class NoRiskForecast: RiskHeaderConfiguration(
        "No risk forecast for your location",
        leadingIcon = {
            Icon(painterResource(R.drawable.partly_cloudy_day_multicolor), null, tint = Color.Unspecified)
        },
        trailingIcon = {
            LocationIcon()
        }
    )

    class LocationServicesDisabled: RiskHeaderConfiguration(
        "Location services disabled",
        leadingIcon = {
            Icon(location_off, contentDescription = null)
        }
    )

    data class NamedForecast(private val color: Color, override val label: String): RiskHeaderConfiguration(
        label = label,
        leadingIcon = {
            Icon(radio_button_checked, contentDescription = null, tint = color)
        },
        trailingIcon = {
            LocationIcon()
        }
    )
}

@Composable
fun RiskHeaderCore(
    configuration: RiskHeaderConfiguration
) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        configuration.leadingIcon()
        Spacer(Modifier.width(4.dp))
        Text(configuration.label, fontWeight = FontWeight.Medium)
        Spacer(Modifier.weight(1f))
        configuration.trailingIcon?.invoke()
    }
}

@Composable
@Preview(showBackground = true, widthDp = 128 * 3)
private fun RiskHeaderPreview() {
    Column {
        RiskHeaderCore(RiskHeaderConfiguration.NoRiskForecast())
        RiskHeaderCore(RiskHeaderConfiguration.LocationServicesDisabled())
        RiskHeaderCore(RiskHeaderConfiguration.NamedForecast(RedzoneColor.GeneralThunderstorm, "General thunderstorms risk"))
        RiskHeaderCore(RiskHeaderConfiguration.NamedForecast(RedzoneColor.Marginal, "Marginal risk"))
        RiskHeaderCore(RiskHeaderConfiguration.NamedForecast(RedzoneColor.Slight, "Slight risk"))
        RiskHeaderCore(RiskHeaderConfiguration.NamedForecast(RedzoneColor.Enhanced, "Enhanced risk"))
        RiskHeaderCore(RiskHeaderConfiguration.NamedForecast(RedzoneColor.Moderate, "Moderate risk"))
        RiskHeaderCore(RiskHeaderConfiguration.NamedForecast(RedzoneColor.High, "High risk"))
    }
}
