package com.example.retailbankdemoapp.features.home.account_details

import androidx.lifecycle.ViewModel
import com.example.retailbankdemoapp.core.domain.model.BankAccount
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class AccountDetailsViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(AccountDetailsUiState())
    val uiState = _uiState.asStateFlow()

    fun setAccount(account: BankAccount) {
        _uiState.update {
            it.copy(
                isLoading = false,
                account = account,
                error = null
            )
        }
    }

    fun clearAccount() {
        _uiState.update {
            AccountDetailsUiState()
        }
    }
}
