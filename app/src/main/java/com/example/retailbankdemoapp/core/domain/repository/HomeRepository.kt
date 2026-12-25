package com.example.retailbankdemoapp.core.domain.repository

import com.example.retailbankdemoapp.core.common.ApiResult
import com.example.retailbankdemoapp.core.domain.model.Customer

interface HomeRepository {
    suspend fun getCustomer(forceRefresh: Boolean = false): ApiResult<Customer>
    fun clearCache()
}
