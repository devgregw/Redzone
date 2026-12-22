package dev.gregwhatley.redzone.service.outlook

import io.github.elcolto.geokjson.geojson.FeatureCollection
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
}