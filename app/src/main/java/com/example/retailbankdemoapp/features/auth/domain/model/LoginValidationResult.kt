package com.example.retailbankdemoapp.features.auth.domain.model


sealed interface LoginValidationResult {

    data object Valid : LoginValidationResult

    data object InvalidUsername : LoginValidationResult

    data object InvalidPassword : LoginValidationResult
}
