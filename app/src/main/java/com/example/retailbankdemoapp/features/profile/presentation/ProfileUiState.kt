package com.example.retailbankdemoapp.features.profile.presentation

import com.example.retailbankdemoapp.core.domain.model.Customer

data class ProfileUiState(
    val isLoading: Boolean = false,
    val customer: Customer? = null,
    val errorMessage: String? = null
)
