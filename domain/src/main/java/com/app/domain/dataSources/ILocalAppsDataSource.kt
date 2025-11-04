package com.app.domain.dataSources

import com.app.domain.entities.AppType
import com.app.domain.entities.TopApps
import kotlinx.coroutines.flow.Flow

interface ILocalAppsDataSource {

    fun fetchFreeApps(): Flow<TopApps>

    fun fetchPaidApps(): Flow<TopApps>

    suspend fun replaceFreeApps(value: TopApps)

    suspend fun replacePaidApps(value: TopApps)

    suspend fun updateFavorite(appId: String, isFavorite: Boolean)

    suspend fun getFavoriteIds(type: AppType): Set<String>
}