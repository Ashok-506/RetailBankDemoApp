package com.example.retailbankdemoapp.features.home.di

import com.example.retailbankdemoapp.features.home.data.remote.UserApiService
import com.example.retailbankdemoapp.features.home.data.repository.HomeRepositoryImpl
import com.example.retailbankdemoapp.core.domain.repository.HomeRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UserModule {


    @Provides
    @Singleton
    fun provideUserApiService(retrofit: Retrofit): UserApiService {
        return retrofit.create(UserApiService::class.java)
    }
}

@Module
@InstallIn(SingletonComponent::class)
abstract class UserRepository {


    @Binds
    @Singleton
    abstract fun bindsUserRepository(homeRepositoryImpl: HomeRepositoryImpl): HomeRepository

}
