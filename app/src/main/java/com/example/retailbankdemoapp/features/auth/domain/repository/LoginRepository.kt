package com.example.retailbankdemoapp.features.auth.domain.repository

import com.example.retailbankdemoapp.features.auth.domain.model.LoginResult

interface LoginRepository {

    suspend fun login(
        username: String,
        password: String
    ): LoginResult
}