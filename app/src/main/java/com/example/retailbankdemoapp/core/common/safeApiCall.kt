package com.example.retailbankdemoapp.core.common

import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException

class SafeApiCall @Inject constructor(
    private val apiErrorMapper: ApiErrorMapper
) {
    suspend fun <T> execute(
        call: suspend () -> T
    ): ApiResult<T> {

        return try {
            ApiResult.Success(call())
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            ApiResult.Error(apiErrorMapper.map(e))
        }
    }
}