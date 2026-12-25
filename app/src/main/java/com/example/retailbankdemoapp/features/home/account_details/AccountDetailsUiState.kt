package com.example.retailbankdemoapp.features.home.account_details

import com.example.retailbankdemoapp.core.domain.model.BankAccount

data class AccountDetailsUiState(
    val isLoading: Boolean = false,
    val account: BankAccount? = null,
    val error: String? = null
)
