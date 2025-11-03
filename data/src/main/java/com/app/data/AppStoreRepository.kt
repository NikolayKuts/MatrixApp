package com.app.data

import com.app.data.local.ILocalAppsDataStore
import com.app.data.remote.IRemoteAppsDataStore
import com.app.domain.entities.TopApps
import com.app.domain.repositories.IAppStoreRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.onStart

class AppStoreRepository(
    private val localAppDataStore: ILocalAppsDataStore,
    private val remoteAppDataStore: IRemoteAppsDataStore,
) : IAppStoreRepository {

    override fun fetchFreeApps(): Flow<TopApps> {
        return localAppDataStore.fetchFreeApps()
            .onStart { refreshFreeApps() }
    }

    override fun fetchPaidApps(): Flow<TopApps> {
        return localAppDataStore.fetchPaidApps()
            .onStart { refreshPaidApps() }
    }

    private suspend fun refreshFreeApps() {
        val freeApps = remoteAppDataStore.fetchFreeApps()

        localAppDataStore.replaceFreeApps(freeApps)
    }

    private suspend fun refreshPaidApps() {
        val paidApps = remoteAppDataStore.fetchPaidApps()

        localAppDataStore.replacePaidApps(paidApps)
    }
}