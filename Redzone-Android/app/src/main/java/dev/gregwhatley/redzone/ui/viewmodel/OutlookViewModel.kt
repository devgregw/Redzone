package dev.gregwhatley.redzone.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import dev.gregwhatley.redzone.service.core.VolleyRequestAdapter
import dev.gregwhatley.redzone.service.outlook.OutlookResponse
import dev.gregwhatley.redzone.service.outlook.OutlookService
import dev.gregwhatley.redzone.service.outlook.OutlookType
import kotlinx.coroutines.flow.MutableStateFlow

class OutlookViewModel(application: Application): AndroidViewModel(application) {
    private val mResponse: MutableStateFlow<Result<OutlookResponse?>> = MutableStateFlow(Result.success(null))
    private val adapter = VolleyRequestAdapter(application)
    private val service = OutlookService(adapter)

    val response get() = mResponse

    suspend fun fetchOutlook(outlook: OutlookType) {

        mResponse.value = Result.success(null)

        mResponse.value = runCatching {
            service.fetchOutlook(outlook)
        }
    }
}

suspend fun <T, R> T.runCatching(operation: suspend T.() -> R): Result<R> {
    return try {
        Result.success(operation())
    } catch (ex: Throwable) {
        Result.failure(ex)
    }
}
