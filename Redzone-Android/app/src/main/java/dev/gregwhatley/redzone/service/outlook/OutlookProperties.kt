package dev.gregwhatley.redzone.service.outlook

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.google.android.gms.maps.model.Dash
import com.google.android.gms.maps.model.Gap
import com.google.android.gms.maps.model.PatternItem
import dev.gregwhatley.redzone.util.fromRGBHex
import io.github.elcolto.geokjson.geojson.Feature
import io.github.elcolto.geokjson.geojson.Geometry

data class OutlookProperties(val id: String, val title: String, val fillColor: Color, val strokeColor: Color) {
    val severity = OutlookSeverity.fromID(id)

    val severityFill: Color = if (severity.isCIG) Color.Transparent else fillColor.copy(alpha = 0.25f)
    val severityStrokePattern: List<PatternItem>? = when (severity) {
        is OutlookSeverity.Significant, is OutlookSeverity.SigProbabilistic -> listOf(Dash(5.dp.value), Dash(5.dp.value))
        is OutlookSeverity.CIG1 -> listOf(Dash(8.dp.value), Gap(8.dp.value))
        is OutlookSeverity.CIG2 -> listOf(Dash(16.dp.value), Gap(16.dp.value))
        is OutlookSeverity.CIG3 -> listOf(Dash(24.dp.value), Gap(24.dp.value))
        else -> null
    }
}

val Feature<Geometry>.outlookProperties: OutlookProperties
    get() = OutlookProperties(
        properties["LABEL"] as? String ?: "",
        properties["LABEL2"] as? String ?: "",
        (properties["fill"] as? String)?.let { Color.fromRGBHex(it) } ?: Color.Black,
        (properties["stroke"] as? String)?.let { Color.fromRGBHex(it) } ?: Color.Black,

    )

