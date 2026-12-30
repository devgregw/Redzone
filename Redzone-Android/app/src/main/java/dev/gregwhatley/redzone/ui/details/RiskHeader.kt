package dev.gregwhatley.redzone.ui.details

import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.LoadingIndicator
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
import dev.gregwhatley.redzone.R
import dev.gregwhatley.redzone.ui.icons.location_off
import dev.gregwhatley.redzone.ui.icons.location_on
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

sealed class RiskHeaderConfiguration private constructor(open val label: String, val leadingIcon: @Composable RowScope.() -> Unit, val trailingIcon: (@Composable RowScope.() -> Unit)? = null) {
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

    @OptIn(ExperimentalMaterial3ExpressiveApi::class)
    class Loading: RiskHeaderConfiguration(
        "Loading...",
        leadingIcon = {
            LoadingIndicator()
        }
    )

    data class Error(override val label: String): RiskHeaderConfiguration(
        label,
        leadingIcon = {
        }
    )

    data class ConvectiveForecast(val color: Color, override val label: String, val cigLevel: Int? = null): RiskHeaderConfiguration(
        label = label,
        leadingIcon = {
            Icon(radio_button_checked, contentDescription = null, tint = color)
            when (cigLevel) {
                1 -> Icon(painterResource(R.drawable.exclamationmark), contentDescription = null, tint = RedzoneColor.Moderate)
                2 -> Icon(painterResource(R.drawable.exclamationmark_2), contentDescription = null, tint = RedzoneColor.Moderate)
                3 -> Icon(painterResource(R.drawable.exclamationmark_3), contentDescription = null, tint = RedzoneColor.Moderate)
            }
        },
        trailingIcon = {
            LocationIcon()
        }
    )
    
    data class FireForecast(val windColor: Color?, val dryTsColor: Color?, override val label: String): RiskHeaderConfiguration(
        label = label,
        leadingIcon = {
            windColor?.let { Icon(radio_button_checked, contentDescription = null, tint = it) }
            dryTsColor?.let { Icon(radio_button_checked, contentDescription = null, tint = it) }
        },
        trailingIcon = {
            LocationIcon()
        }
    )

    override fun hashCode(): Int = when (this) {
        is Loading, is LocationServicesDisabled, is NoRiskForecast, is Error -> label.hashCode()
        is ConvectiveForecast -> arrayOf(color.hashCode(), label.hashCode(), cigLevel.hashCode()).contentHashCode()
        is FireForecast -> arrayOf(windColor.hashCode(), dryTsColor.hashCode(), label.hashCode()).contentHashCode()
    }

    override fun equals(other: Any?): Boolean =
        (other as? RiskHeaderConfiguration)?.let { other -> other.hashCode() == this.hashCode() } ?: false
}

@Composable
fun RiskHeaderCore(
    configuration: RiskHeaderConfiguration
) {
    Crossfade(configuration) { configuration ->
        Row(modifier = Modifier.fillMaxWidth().height(48.dp), horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
            configuration.leadingIcon(this)
            Text(configuration.label, fontWeight = FontWeight.Medium)
            Spacer(Modifier.weight(1f))
            configuration.trailingIcon?.invoke(this)
        }
    }
}

@Composable
@Preview(showBackground = true, widthDp = 128 * 3)
private fun RiskHeaderPreview() {
    Column {
        RiskHeaderCore(RiskHeaderConfiguration.NoRiskForecast())
        RiskHeaderCore(RiskHeaderConfiguration.LocationServicesDisabled())
        RiskHeaderCore(RiskHeaderConfiguration.Loading())
        RiskHeaderCore(RiskHeaderConfiguration.ConvectiveForecast(RedzoneColor.GeneralThunderstorm, "General thunderstorms risk"))
        RiskHeaderCore(RiskHeaderConfiguration.ConvectiveForecast(RedzoneColor.Marginal, "Marginal risk"))
        RiskHeaderCore(RiskHeaderConfiguration.ConvectiveForecast(RedzoneColor.Slight, "Slight risk"))
        RiskHeaderCore(RiskHeaderConfiguration.ConvectiveForecast(RedzoneColor.Enhanced, "Enhanced risk"))
        RiskHeaderCore(RiskHeaderConfiguration.ConvectiveForecast(RedzoneColor.Moderate, "Moderate risk"))
        RiskHeaderCore(RiskHeaderConfiguration.ConvectiveForecast(RedzoneColor.High, "High risk"))
        RiskHeaderCore(RiskHeaderConfiguration.ConvectiveForecast(RedzoneColor.High, "30% Tornado Risk", 1))
        RiskHeaderCore(RiskHeaderConfiguration.ConvectiveForecast(RedzoneColor.High, "30% Tornado Risk", 2))
        RiskHeaderCore(RiskHeaderConfiguration.ConvectiveForecast(RedzoneColor.High, "30% Tornado Risk", 3))
        RiskHeaderCore(RiskHeaderConfiguration.FireForecast(RedzoneColor.ElevWindRH, null, "Elevated Fire Risk"))
        RiskHeaderCore(RiskHeaderConfiguration.FireForecast(RedzoneColor.ElevWindRH, RedzoneColor.IsoDryT, "Elevated Fire Risk"))
        RiskHeaderCore(RiskHeaderConfiguration.FireForecast(null, RedzoneColor.IsoDryT, "Isolated Dry Thunderstorm Risk"))
    }
}
