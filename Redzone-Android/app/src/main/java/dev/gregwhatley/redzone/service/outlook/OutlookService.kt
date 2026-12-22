package dev.gregwhatley.redzone.service.outlook

import dev.gregwhatley.redzone.service.core.RequestAdaptable
import kotlinx.serialization.json.Json
import java.net.URL

class OutlookService(val adapter: RequestAdaptable) {
    private val base = "https://redzone.gregwhatley.dev/api/v2"

    suspend fun fetchOutlook(request: OutlookType): OutlookResponse {
        val url = URL("$base/${request.path}")
        val data = adapter.data(url)
        val response = Json.decodeFromString(OutlookResponse.serializer(), data)
        return response
    }
}
