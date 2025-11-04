package com.app.domain.useCases

import com.app.domain.repositories.IAppStoreRepository

class RefreshPaidAppsUseCase(
    private val appStoreRepository: IAppStoreRepository
) {
    suspend operator fun invoke() {
        appStoreRepository.refreshPaidApps()
    }
}