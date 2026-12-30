package dev.gregwhatley.redzone.service.outlook

import android.location.Location
import dev.gregwhatley.redzone.util.castGeometryOrNull
import dev.gregwhatley.redzone.util.mapValuesNotNull
import dev.gregwhatley.redzone.util.pointInMultiPolygon
import io.github.elcolto.geokjson.geojson.Feature
import io.github.elcolto.geokjson.geojson.FeatureCollection
import io.github.elcolto.geokjson.geojson.MultiPolygon
import io.github.elcolto.geokjson.geojson.Position
import kotlinx.serialization.Serializable

@Serializable
data class OutlookResponse(val groups: Map<GroupIdentifier, FeatureCollection>, val cached: Boolean = false, val fallback: Boolean = false) {
    @Serializable
    enum class GroupIdentifier(val value: String) {
        convectivePrimary("convectivePrimary"),
        convectiveCIG("convectiveCIG"),
        fireWindRH("fireWindRH"),
        fireDryTs("fireWindTs")
    }

    fun resolveOutlook(location: Position): ResolvedOutlook =
        groups
            .mapValuesNotNull { collection ->
                collection.features
                    .sortedByDescending { feat -> feat.outlookProperties.severity }
                    .mapNotNull { feat -> feat.castGeometryOrNull<MultiPolygon>() }
                    .firstOrNull { feat -> pointInMultiPolygon(location, feat.getGeometry()) }
            }

    fun resolveOutlook(location: Location) =
        resolveOutlook(Position(location.longitude, location.latitude))
}

typealias ResolvedOutlook = Map<OutlookResponse.GroupIdentifier, Feature<MultiPolygon>>
