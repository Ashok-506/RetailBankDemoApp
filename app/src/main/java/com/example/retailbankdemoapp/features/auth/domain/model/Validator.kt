package com.example.retailbankdemoapp.features.auth.domain.model

import javax.inject.Inject


class LoginValidator @Inject constructor() {

    fun validate(
        username: String,
        password: String
    ): LoginValidationResult {

        return when {
            username.isBlank() ->
                LoginValidationResult.InvalidUsername

            password.isBlank() ->
                LoginValidationResult.InvalidPassword

            else ->
                LoginValidationResult.Valid
        }
    }
}
