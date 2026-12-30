package dev.gregwhatley.redzone.ui.map.content

import androidx.compose.runtime.Composable
import com.google.maps.android.compose.GoogleMapComposable
import dev.gregwhatley.redzone.service.outlook.OutlookResponse
import dev.gregwhatley.redzone.service.outlook.outlookProperties
import io.github.elcolto.geokjson.geojson.MultiPolygon

@Composable
@GoogleMapComposable
fun OutlookMapContent(response: OutlookResponse) {
    response.groups.entries.forEach { group ->
        group.value.features.forEach { feature ->
            (feature.geometry as? MultiPolygon)?.let { multiPolygon ->
                OutlookPolygon(multiPolygon, feature.outlookProperties)
            }
        }
    }
}
