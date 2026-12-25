package com.example.retailbankdemoapp.features.home.data.remote

data class UserDto(
    val id: Int,
    val name: String,
    val username: String,
    val email: String,
    val accounts_dto: List<BankAccountDto>? = null
)
