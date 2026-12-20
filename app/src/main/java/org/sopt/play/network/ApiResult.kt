package org.sopt.play.network

import kotlinx.coroutines.CancellationException

class ApiException(
    message: String?,
    cause: Throwable
) : Exception(message, cause)

suspend fun <T> apiResult(block: suspend () -> T): Result<T> = try {
    Result.success(block())
} catch (exception: CancellationException) {
    throw exception
} catch (exception: Exception) {
    Result.failure(ApiException(exception.serverMessage(), exception))
}
