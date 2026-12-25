package com.example.retailbankdemoapp.features.auth.presentation.login

sealed interface LoginUiEvent {

    data class LoginClicked(
        val username: String,
        val password: String
    ) : LoginUiEvent


}