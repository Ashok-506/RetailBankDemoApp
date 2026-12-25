package com.example.retailbankdemoapp.features.home.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.retailbankdemoapp.core.common.ApiErrorMessage.errorMessageMapper
import com.example.retailbankdemoapp.core.common.ApiResult
import com.example.retailbankdemoapp.core.domain.usecase.GetCustomerUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException


@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getCustomerUseCase: GetCustomerUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    private var hasLoaded = false
    private var loadJob: Job? = null

    init {
        loadCustomer(forceRefresh = true)
    }

    fun loadCustomer(forceRefresh: Boolean = false) {

        // Avoid unnecessary API calls when data is already loaded.
        if (hasLoaded && !forceRefresh) return

        // Prevent duplicate API requests.
        if (loadJob?.isActive == true) return

        loadJob = viewModelScope.launch {

            _uiState.update {
                it.copy(
                    isLoading = true,
                    errorMessage = null
                )
            }

            try {
                when (val result = getCustomerUseCase(forceRefresh)) {

                    is ApiResult.Success -> {

                        hasLoaded = true

                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                customer = result.data,
                                accounts = result.data.accounts,
                                errorMessage = null
                            )
                        }
                    }

                    is ApiResult.Error -> {

                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                errorMessage = errorMessageMapper(result.error)
                            )
                        }
                    }
                }

            } catch (exception: CancellationException) {

                // Never swallow coroutine cancellation.
                throw exception

            } catch (exception: Exception) {

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage =
                            "Unable to load customer information. Please try again."
                    )
                }

            } finally {
                loadJob = null
            }
        }
    }

    fun retry() {
        loadCustomer(forceRefresh = true)
    }
}
