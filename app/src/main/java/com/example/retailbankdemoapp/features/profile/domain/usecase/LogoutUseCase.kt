package com.example.retailbankdemoapp.features.profile.domain.usecase

import com.example.retailbankdemoapp.core.domain.repository.HomeRepository
import com.example.retailbankdemoapp.features.session.SessionRepository
import javax.inject.Inject

class LogoutUseCase @Inject constructor(
    private val sessionRepository: SessionRepository,
    private val homeRepository: HomeRepository
) {
    suspend operator fun invoke() {
        sessionRepository.clearSession()
        homeRepository.clearCache()
    }
}