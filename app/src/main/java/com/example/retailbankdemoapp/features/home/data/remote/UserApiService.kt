package com.example.retailbankdemoapp.features.home.data.remote


import retrofit2.http.GET

interface UserApiService {

    @GET("users")
    suspend fun getUsers(): List<UserDto>
}