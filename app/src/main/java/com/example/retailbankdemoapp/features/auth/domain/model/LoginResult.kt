package com.example.retailbankdemoapp.features.auth.domain.model


sealed interface LoginResult {

    data object Success : LoginResult

    data class ValidationError(val reason: LoginValidationResult) : LoginResult

    data class Error(val message: String) : LoginResult
}
