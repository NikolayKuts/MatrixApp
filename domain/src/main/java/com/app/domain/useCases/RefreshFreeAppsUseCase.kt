package com.app.domain.useCases

import com.app.domain.repositories.IAppStoreRepository

class RefreshFreeAppsUseCase(
    private val appStoreRepository: IAppStoreRepository
) {

    suspend operator fun invoke() {
        appStoreRepository.refreshFreeApps()
    }
}