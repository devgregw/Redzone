package dev.gregwhatley.redzone.ui.map.content

import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.google.maps.android.compose.GoogleMapComposable
import com.google.maps.android.compose.Polygon
import dev.gregwhatley.redzone.service.outlook.OutlookProperties
import dev.gregwhatley.redzone.util.toLatLng
import io.github.elcolto.geokjson.geojson.MultiPolygon

@Composable
@GoogleMapComposable
fun OutlookPolygon(multiPolygon: MultiPolygon, properties: OutlookProperties) =
    multiPolygon.polygons.forEach { polygon ->
        polygon.coordinates.firstOrNull()?.let { exterior ->
            val holes = polygon.coordinates.drop(1)
            Polygon(
                points = exterior.map { it.toLatLng() },
                holes = holes.map { pg -> pg.map { it.toLatLng() } },
                fillColor = properties.severityFill,
                strokeColor = properties.strokeColor,
                strokeWidth = 8.dp.value,
                strokePattern = properties.severityStrokePattern,
                zIndex = properties.severity.comparableValue.toFloat()
            )
        }
    }
