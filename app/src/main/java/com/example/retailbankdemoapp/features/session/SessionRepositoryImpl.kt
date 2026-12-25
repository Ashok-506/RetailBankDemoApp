package com.example.retailbankdemoapp.features.session

import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SessionRepositoryImpl @Inject constructor(
    private val sessionManager: SessionManager
) : SessionRepository {

    override suspend fun saveSession() {
        sessionManager.saveSession()
    }

    override suspend fun clearSession() {
        sessionManager.clearSession()
    }

    override fun isLoggedIn(): Flow<Boolean> {
        return sessionManager.isLoggedIn
    }
}