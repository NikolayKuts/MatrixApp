package com.app.domain.useCases

import com.app.domain.repositories.IAppStoreRepository

class UpdateFavoriteStatusUseCase(
    private val appStoreRepository: IAppStoreRepository
) {

    suspend operator fun invoke(appId: String, isFavorite: Boolean) {
        appStoreRepository.updateFavoriteStatus(appId = appId, isFavorite = isFavorite)
    }
}