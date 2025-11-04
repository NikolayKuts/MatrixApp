package com.app.domain.useCases

import com.app.domain.entities.TopApps
import com.app.domain.repositories.IAppStoreRepository
import kotlinx.coroutines.flow.Flow

class FetchFreeAppsUseCase(
    private val appStoreRepository: IAppStoreRepository,
) {

    operator fun invoke(): Flow<TopApps> {
        return appStoreRepository.fetchFreeApps()
    }
}