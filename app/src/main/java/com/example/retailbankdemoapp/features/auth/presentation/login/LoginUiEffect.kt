package com.example.retailbankdemoapp.features.auth.presentation.login

sealed interface LoginUiEffect {

    data object NavigateToHome : LoginUiEffect

}