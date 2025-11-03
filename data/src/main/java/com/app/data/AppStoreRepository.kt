package com.app.data

import com.app.domain.dataSources.ILocalAppsDataSource
import com.app.domain.dataSources.IRemoteAppsDataSource
import com.app.domain.entities.TopApps
import com.app.domain.repositories.IAppStoreRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.onStart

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

    private suspend fun refreshFreeApps() {
        val freeApps = remoteAppDataSource.fetchFreeApps()

        localAppDataSource.replaceFreeApps(freeApps)
    }

    private suspend fun refreshPaidApps() {
        val paidApps = remoteAppDataSource.fetchPaidApps()

        localAppDataSource.replacePaidApps(paidApps)
    }
}