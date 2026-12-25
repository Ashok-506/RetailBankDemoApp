package com.example.retailbankdemoapp.core.domain.model

data class Customer(
    val id: Int,
    val name: String,
    val username: String,
    val email: String,
    val accounts: List<BankAccount>
)
