package com.example.retailbankdemoapp.features.home.data.remote


object MockAccountsData{

    fun getMockAccounts(): List<BankAccountDto> {
        return listOf(
            BankAccountDto(
                accountType = "Current Account",
                accountNumber = "12345678901234",
                balance = "£5,250.00"
            ),
            BankAccountDto(
                accountType = "Savings Account",
                accountNumber = "56789012345678",
                balance = "£12,750.00"
            ),
            BankAccountDto(
                accountType = "Credit Card",
                accountNumber = "90123456789012",
                balance = "£1,200.00"
            )
        )
    }
}