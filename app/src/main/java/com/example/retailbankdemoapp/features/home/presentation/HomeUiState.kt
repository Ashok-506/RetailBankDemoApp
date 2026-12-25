package com.example.retailbankdemoapp.features.home.presentation

import com.example.retailbankdemoapp.core.domain.model.BankAccount
import com.example.retailbankdemoapp.core.domain.model.Customer

data class HomeUiState(
    val isLoading: Boolean = false,
    val customer: Customer? = null,
    val accounts: List<BankAccount> = emptyList(),
    val errorMessage: String? = null
)
