package com.example.retailbankdemoapp.features.home.data.mapper

import com.example.retailbankdemoapp.features.home.data.remote.BankAccountDto
import com.example.retailbankdemoapp.features.home.data.remote.UserDto
import com.example.retailbankdemoapp.core.domain.model.BankAccount
import com.example.retailbankdemoapp.core.domain.model.Customer

fun UserDto.toDomain(list: List<BankAccountDto>): Customer {
    return Customer(
        id = id,
        name = name,
        username = username,
        email = email,
        accounts = list.map { it.toDomain() })
}

fun BankAccountDto.toDomain(): BankAccount {
    return BankAccount(
        accountType = accountType.orEmpty(),
        accountNumber = accountNumber.orEmpty(),
        balance = balance.orEmpty()
    )
}
