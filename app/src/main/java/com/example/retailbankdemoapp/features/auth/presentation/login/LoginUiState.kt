package com.example.retailbankdemoapp.features.auth.presentation.login

data class LoginUiState(
    val isLoading: Boolean = false,
    val isSessionCheckComplete: Boolean = false,
    val isLoggedIn: Boolean = false,
    val usernameError: String? = null,
    val passwordError: String? = null,
    val loginError: String? = null
)
