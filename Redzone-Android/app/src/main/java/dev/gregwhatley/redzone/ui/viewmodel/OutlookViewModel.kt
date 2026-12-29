package dev.gregwhatley.redzone.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import dev.gregwhatley.redzone.service.core.VolleyRequestAdapter
import dev.gregwhatley.redzone.service.outlook.OutlookResponse
import dev.gregwhatley.redzone.service.outlook.OutlookService
import dev.gregwhatley.redzone.service.outlook.OutlookType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.WhileSubscribed
import kotlinx.coroutines.flow.stateIn
import kotlin.contracts.ExperimentalContracts
import kotlin.contracts.InvocationKind
import kotlin.contracts.contract
import kotlin.time.Duration.Companion.seconds

class OutlookViewModel(application: Application): AndroidViewModel(application) {
    private val adapter = VolleyRequestAdapter(application)
    private val mResponse: MutableStateFlow<FetchResult<OutlookResponse>> = MutableStateFlow(FetchResult.loading())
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

suspend fun <T, R> T.suspendCatching(operation: suspend T.() -> R): Result<R> =
    try {
        Result.success(operation())
    } catch (ex: Throwable) {
        Result.failure(ex)
    }

sealed class FetchResult<T> {
    class Loading<T>: FetchResult<T>()
    data class Success<T>(val value: T): FetchResult<T>()
    data class Failure<T>(val cause: Throwable): FetchResult<T>()

    companion object {
        fun <T> success(value: T): FetchResult<T> = Success(value)
        fun <T> failure(cause: Throwable): FetchResult<T> = Failure<T>(cause)
        fun <T> loading(): FetchResult<T> = Loading<T>()
        fun <T> from(result: Result<T>) = result.fold(
            onSuccess = { success(it) },
            onFailure = { failure(it) }
        )
    }

    inline val isLoading get() = this is Loading
    inline val isSuccess get() = this is Success
    inline val isFailure get() = this is Failure

    @OptIn(ExperimentalContracts::class)
    inline fun onLoading(operation: () -> Unit): FetchResult<T> {
        contract {
            callsInPlace(operation, InvocationKind.AT_MOST_ONCE)
        }
        if (isLoading) operation()
        return this
    }

    @OptIn(ExperimentalContracts::class)
    inline fun onSuccess(operation: (T) -> Unit): FetchResult<T> {
        contract {
            callsInPlace(operation, InvocationKind.AT_MOST_ONCE)
        }
        (this as? Success)?.let { operation(it.value) }
        return this
    }

    @OptIn(ExperimentalContracts::class)
    inline fun onFailure(operation: (Throwable) -> Unit): FetchResult<T> {
        contract {
            callsInPlace(operation, InvocationKind.AT_MOST_ONCE)
        }
        (this as? Failure)?.let { operation(it.cause) }
        return this
    }

    inline fun <R> on(
        success: (T) -> R,
        failure: (Throwable) -> R,
        loading: () -> R
    ): R = when (this) {
        is Failure -> failure(cause)
        is Success -> success(value)
        is Loading -> loading()
    }

    fun getOrNull() = (this as? Success)?.value
}
