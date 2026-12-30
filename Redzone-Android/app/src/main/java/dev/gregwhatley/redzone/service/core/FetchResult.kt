package dev.gregwhatley.redzone.service.core

import kotlin.contracts.ExperimentalContracts
import kotlin.contracts.InvocationKind
import kotlin.contracts.contract

sealed class FetchResult<T> {
    class Loading<T>: FetchResult<T>()
    data class Success<T>(val value: T): FetchResult<T>()
    data class Failure<T>(val cause: Throwable): FetchResult<T>()

    companion object {
        fun <T> success(value: T): FetchResult<T> = Success(value)
        fun <T> failure(cause: Throwable): FetchResult<T> = Failure(cause)
        fun <T> loading(): FetchResult<T> = Loading()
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

    override fun hashCode(): Int =
        when (this) {
            is Loading -> "Loading".hashCode()
            is Success -> arrayOf("Success".hashCode(), value.hashCode()).contentHashCode()
            is Failure -> arrayOf("Failure".hashCode(), cause.message.hashCode()).contentHashCode()
        }

    override fun equals(other: Any?): Boolean =
        (other as? FetchResult<T>)?.let { other.hashCode() == this.hashCode() } ?: false
}