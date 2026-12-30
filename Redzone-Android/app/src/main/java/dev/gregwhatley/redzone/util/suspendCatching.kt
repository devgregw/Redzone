package dev.gregwhatley.redzone.util

suspend fun <T, R> T.suspendCatching(operation: suspend T.() -> R): Result<R> =
    try {
        Result.success(operation())
    } catch (ex: Throwable) {
        Result.failure(ex)
    }
