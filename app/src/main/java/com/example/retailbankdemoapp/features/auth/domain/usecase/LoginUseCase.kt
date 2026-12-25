package com.example.retailbankdemoapp.features.auth.domain.usecase

import com.example.retailbankdemoapp.features.auth.domain.model.LoginResult
import com.example.retailbankdemoapp.features.auth.domain.model.LoginValidationResult
import com.example.retailbankdemoapp.features.auth.domain.model.LoginValidator
import com.example.retailbankdemoapp.features.auth.domain.repository.LoginRepository
import com.example.retailbankdemoapp.features.session.SessionRepository
import javax.inject.Inject


class LoginUseCase @Inject constructor(
    private val validator: LoginValidator,
    private val repository: LoginRepository,
    private val sessionRepository: SessionRepository
) {

    suspend operator fun invoke(
        username: String,
        password: String
    ): LoginResult {

        //  Validate credentials
        val validationResult = validator.validate(
            username = username,
            password = password
        )

        // Stop if validation fails
        if (validationResult != LoginValidationResult.Valid) {
            return LoginResult.ValidationError(validationResult)
        }

        // Continue authentication
        return when (val res = repository.login(username, password)) {

            is LoginResult.Success -> {
                sessionRepository.saveSession()
                LoginResult.Success
            }

            else -> res
        }
    }
}
