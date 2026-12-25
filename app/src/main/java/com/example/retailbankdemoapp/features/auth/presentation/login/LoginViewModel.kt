package com.example.retailbankdemoapp.features.auth.presentation.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.retailbankdemoapp.features.auth.domain.usecase.LoginUseCase
import com.example.retailbankdemoapp.features.auth.domain.model.LoginResult
import com.example.retailbankdemoapp.features.auth.domain.model.LoginValidationResult
import com.example.retailbankdemoapp.features.session.SessionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException


@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase,
    private val sessionRepository: SessionRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState = _uiState.asStateFlow()

    private val _uiEffect = MutableSharedFlow<LoginUiEffect>(
        replay = 0,
        extraBufferCapacity = 1
    )

    val uiEffect = _uiEffect.asSharedFlow()

    init {
        checkExistingSession()
    }

    private fun checkExistingSession() {
        viewModelScope.launch {
            try {
                val isLoggedIn = sessionRepository.isLoggedIn().first()
                if (isLoggedIn) {
                    _uiState.update {
                        it.copy(
                            isSessionCheckComplete = true,
                            isLoggedIn = true
                        )
                    }
                    _uiEffect.emit(LoginUiEffect.NavigateToHome)
                } else {
                    _uiState.update { it.copy(isSessionCheckComplete = true) }
                }
            } catch (e: Exception) {
                _uiState.update { it.copy(isSessionCheckComplete = true) }
            }
        }
    }

    fun onEvent(event: LoginUiEvent) {

        when (event) {

            is LoginUiEvent.LoginClicked -> {
                login(event.username, event.password)
            }

        }
    }

    private fun login(username: String, password: String) {

        if (_uiState.value.isLoading) return

        viewModelScope.launch {

            _uiState.update {
                it.copy(
                    isLoading = true,
                    usernameError = null,
                    passwordError = null,
                    loginError = null
                )
            }

            try {
                when (val result = loginUseCase(username, password)) {

                    LoginResult.Success -> {
                        _uiState.update {
                            it.copy(isLoading = false)
                        }
                        _uiEffect.emit(LoginUiEffect.NavigateToHome)
                    }

                    is LoginResult.ValidationError -> {
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                usernameError = if (
                                    result.reason == LoginValidationResult.InvalidUsername
                                ) "Please enter username" else null,
                                passwordError = if (
                                    result.reason == LoginValidationResult.InvalidPassword
                                ) "Please enter password" else null
                            )
                        }
                    }

                    is LoginResult.Error -> {
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                loginError = result.message
                            )
                        }
                    }
                }

            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        loginError = "Something went wrong"
                    )
                }
            }
        }
    }
}
