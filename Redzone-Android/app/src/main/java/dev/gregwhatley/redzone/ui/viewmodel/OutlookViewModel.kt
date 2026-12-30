package dev.gregwhatley.redzone.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import dev.gregwhatley.redzone.service.core.FetchResult
import dev.gregwhatley.redzone.service.core.VolleyRequestAdapter
import dev.gregwhatley.redzone.service.outlook.OutlookResponse
import dev.gregwhatley.redzone.service.outlook.OutlookService
import dev.gregwhatley.redzone.service.outlook.OutlookType
import dev.gregwhatley.redzone.util.suspendCatching
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.WhileSubscribed
import kotlinx.coroutines.flow.stateIn
import kotlin.time.Duration.Companion.seconds

class OutlookViewModel(application: Application): AndroidViewModel(application) {
    private val adapter = VolleyRequestAdapter(application)
    private val mResponse: MutableStateFlow<FetchResult<OutlookResponse>> = MutableStateFlow(
        FetchResult.loading())
    private val service = OutlookService(adapter)

    val response = mResponse.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5.seconds),
        initialValue = FetchResult.loading()
    )

    suspend fun fetchOutlook(outlook: OutlookType) {
        mResponse.value = FetchResult.loading()

        mResponse.value = FetchResult.from(suspendCatching { service.fetchOutlook(outlook) })
    }
}
