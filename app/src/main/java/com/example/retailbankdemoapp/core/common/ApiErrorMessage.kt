package com.example.retailbankdemoapp.core.common

object ApiErrorMessage {

    fun errorMessageMapper(error: ApiError): String =
        when (error) {
            ApiError.Unauthorized -> "Session expired. Please login again"
            ApiError.Network -> "Please check your internet connection"
            ApiError.Server -> "Server error. Please try again"
            ApiError.NotFound -> "Customer details not found"
            ApiError.Forbidden -> "User doesn't have permission"
            ApiError.BadRequest -> "Invalid request parameters"
            ApiError.Unknown -> "Something went wrong"
        }
}