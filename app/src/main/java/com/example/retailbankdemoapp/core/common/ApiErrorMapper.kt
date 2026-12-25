package com.example.retailbankdemoapp.core.common

import com.example.retailbankdemoapp.core.network.NetworkChecker
import retrofit2.HttpException
import java.io.IOException
import java.net.ConnectException
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import javax.inject.Inject

class ApiErrorMapper @Inject constructor(
    private val networkChecker: NetworkChecker
) {

    fun map(exception: Throwable): ApiError {

        return when (exception) {

            is HttpException -> when (exception.code()) {
                400 -> ApiError.BadRequest
                401 -> ApiError.Unauthorized
                403 -> ApiError.Forbidden
                404 -> ApiError.NotFound
                in 500..599 -> ApiError.Server
                else -> ApiError.Unknown
            }

            is UnknownHostException,
            is SocketTimeoutException,
            is ConnectException,
            is IOException -> {
                if (networkChecker.isNetworkAvailable()) {
                    ApiError.Unknown
                } else {
                    ApiError.Network
                }
            }

            else -> ApiError.Unknown
        }
    }
}