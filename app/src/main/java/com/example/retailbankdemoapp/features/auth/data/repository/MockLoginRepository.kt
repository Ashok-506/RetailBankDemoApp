package com.example.retailbankdemoapp.features.auth.data.repository

import com.example.retailbankdemoapp.core.network.NetworkChecker
import com.example.retailbankdemoapp.features.auth.domain.model.LoginResult
import com.example.retailbankdemoapp.features.auth.domain.repository.LoginRepository
import kotlinx.coroutines.delay
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds


class MockLoginRepository @Inject constructor(
    private val networkChecker: NetworkChecker
) :
    LoginRepository {


    override suspend fun login(username: String, password: String): LoginResult {

        if (!networkChecker.isNetworkAvailable()) return LoginResult.Error("Please check your internet connection")

        delay(1500.milliseconds) // Simulate API response

        return if (
            username == "testuser" &&
            password == "Password123"
        ) {
            LoginResult.Success
        } else {
            LoginResult.Error("Invalid username or password")
        }
    }
}