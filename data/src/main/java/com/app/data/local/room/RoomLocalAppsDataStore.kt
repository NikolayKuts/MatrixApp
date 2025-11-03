package com.app.data.local.room

import com.app.data.local.ILocalAppsDataStore
import com.app.domain.entities.TopApps
import kotlinx.coroutines.flow.Flow

class RoomLocalAppsDataStore(
    dataBase: RoomAppsStoreDatabase
) : ILocalAppsDataStore {

    override fun fetchFreeApps(): Flow<TopApps> {
        TODO("Not yet implemented")
    }

    override fun fetchPaidApps(): Flow<TopApps> {
        TODO("Not yet implemented")
    }

    override suspend fun replaceFreeApps(value: TopApps) {
        TODO("Not yet implemented")
    }

    override suspend fun replacePaidApps(value: TopApps) {
        TODO("Not yet implemented")
    }
}