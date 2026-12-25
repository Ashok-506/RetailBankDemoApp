package com.example.retailbankdemoapp.features.auth.di


import com.example.retailbankdemoapp.features.auth.data.repository.MockLoginRepository
import com.example.retailbankdemoapp.features.auth.domain.model.LoginValidator
import com.example.retailbankdemoapp.features.auth.domain.repository.LoginRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class LoginModule {

    @Binds
    @Singleton
    abstract fun bindLoginRepository(mockLoginRepository: MockLoginRepository): LoginRepository
}

@Module
@InstallIn(SingletonComponent::class)
object ValidatorModule {

    @Provides
    @Singleton
    fun provideLoginValidator(): LoginValidator {
        return LoginValidator()
    }
}