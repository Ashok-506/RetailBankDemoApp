package com.example.retailbankdemoapp.core.common

fun String?.toMaskedAccountNumber(): String {
    if (this.isNullOrBlank()) return ""

    val visibleDigits = takeLast(4)
    val maskedLength = length - visibleDigits.length

    return "*".repeat(maskedLength) + visibleDigits
}