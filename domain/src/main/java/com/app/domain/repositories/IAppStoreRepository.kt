package com.app.domain.repositories

import com.app.domain.entities.TopApps
import kotlinx.coroutines.flow.Flow

interface IAppStoreRepository {

    fun fetchFreeApps(): Flow<TopApps>

    fun fetchPaidApps(): Flow<TopApps>

    suspend fun updateFavoriteStatus(appId: String, isFavorite: Boolean)

    suspend fun refreshFreeApps()

    suspend fun refreshPaidApps()
}