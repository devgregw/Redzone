package dev.gregwhatley.redzone.service.outlook

import dev.gregwhatley.redzone.service.core.RequestAdaptable
import java.net.URL

class OutlookService(val adapter: RequestAdaptable) {
    private val base = "https://redzone.gregwhatley.dev/api"

    suspend fun fetchOutlook(request: OutlookType): String {
        val url = URL("$base/${request.path}")
        val data = adapter.data(url)
        return data
    }
}
