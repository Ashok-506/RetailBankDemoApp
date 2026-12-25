package com.example.retailbankdemoapp.features.session

import kotlinx.coroutines.flow.Flow

interface SessionRepository {

    suspend fun saveSession()
    suspend fun clearSession()
    fun isLoggedIn(): Flow<Boolean>
}