package com.example.retailbankdemoapp.core.domain.usecase

import com.example.retailbankdemoapp.core.common.ApiResult
import com.example.retailbankdemoapp.core.domain.model.Customer
import com.example.retailbankdemoapp.core.domain.repository.HomeRepository
import javax.inject.Inject

class GetCustomerUseCase @Inject constructor(
    private val repository: HomeRepository
) {
    suspend operator fun invoke(forceRefresh: Boolean = false): ApiResult<Customer> {
        return repository.getCustomer(forceRefresh)
    }
}
