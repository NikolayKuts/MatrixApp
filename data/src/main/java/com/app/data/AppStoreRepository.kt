package com.app.data

import com.app.domain.dataSources.ILocalAppsDataSource
import com.app.domain.dataSources.IRemoteAppsDataSource
import com.app.domain.entities.AppItem
import com.app.domain.entities.AppType
import com.app.domain.entities.TopApps
import com.app.domain.repositories.IAppStoreRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.withContext

class AppStoreRepository(
    private val localAppDataSource: ILocalAppsDataSource,
    private val remoteAppDataSource: IRemoteAppsDataSource,
) : IAppStoreRepository {

    override fun fetchFreeApps(): Flow<TopApps> {
        return localAppDataSource.fetchFreeApps()
            .onStart { refreshFreeApps() }
    }

    override fun fetchPaidApps(): Flow<TopApps> {
        return localAppDataSource.fetchPaidApps()
            .onStart { refreshPaidApps() }
    }

    override suspend fun updateFavoriteStatus(appId: String, isFavorite: Boolean) {
        withContext(Dispatchers.IO) {
            localAppDataSource.updateFavorite(appId = appId, isFavorite = isFavorite)
        }
    }

    private suspend fun refreshFreeApps() {
        withContext(Dispatchers.IO) {
            val remoteFreeTopApps = remoteAppDataSource.fetchFreeApps()
            val localFavoriteIds: Set<String> = localAppDataSource.getFavoriteIds(type = AppType.Free)
            val mergedApps = remoteFreeTopApps.applyLocalFavorites(localFavoriteIds)
            val mergedTopApps = remoteFreeTopApps.copy(apps = mergedApps)

            localAppDataSource.replaceFreeApps(mergedTopApps)
        }
    }

    private suspend fun refreshPaidApps() {
        withContext(Dispatchers.IO) {
            val remotePaidTopApps = remoteAppDataSource.fetchPaidApps()
            val localFavoriteIds: Set<String> = localAppDataSource.getFavoriteIds(type = AppType.Paid)
            val mergedApps = remotePaidTopApps.applyLocalFavorites(localFavoriteIds)
            val mergedTopApps = remotePaidTopApps.copy(apps = mergedApps)

            localAppDataSource.replacePaidApps(mergedTopApps)
        }
    }

    private fun TopApps.applyLocalFavorites(localFavoriteIds: Set<String>): List<AppItem> {
        return apps.map { appItem ->
            val isFavoriteLocally = localFavoriteIds.contains(appItem.id)
            if (isFavoriteLocally) {
                appItem.copy(isFavorite = true)
            } else {
                appItem
            }
        }
    }
}