package com.example.retailbankdemoapp.features.home.data.repository

import com.example.retailbankdemoapp.core.common.ApiResult
import com.example.retailbankdemoapp.core.common.SafeApiCall
import com.example.retailbankdemoapp.features.home.data.mapper.toDomain
import com.example.retailbankdemoapp.features.home.data.remote.MockAccountsData
import com.example.retailbankdemoapp.features.home.data.remote.UserApiService
import com.example.retailbankdemoapp.core.domain.model.Customer
import com.example.retailbankdemoapp.core.domain.repository.HomeRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class HomeRepositoryImpl @Inject constructor(
    private val api: UserApiService,
    private val safeApiCall: SafeApiCall
) : HomeRepository {

    private var cachedCustomer: Customer? = null

    override suspend fun getCustomer(forceRefresh: Boolean): ApiResult<Customer> {
        if (!forceRefresh && cachedCustomer != null) {
            return ApiResult.Success(cachedCustomer!!)
        }

        return safeApiCall.execute {
            val users = api.getUsers()

            val customer = users.firstOrNull()
                ?: throw NoSuchElementException("Customer not found")

            val accounts = MockAccountsData.getMockAccounts()

            val domainCustomer = customer.toDomain(accounts)
            cachedCustomer = domainCustomer
            domainCustomer
        }
    }

    override fun clearCache() {
        cachedCustomer = null
    }
}
