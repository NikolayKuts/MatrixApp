package com.app.data.local

import com.app.domain.entities.TopApps
import kotlinx.coroutines.flow.Flow

interface ILocalAppsDataStore {

    fun fetchFreeApps(): Flow<TopApps>

    fun fetchPaidApps(): Flow<TopApps>

    suspend fun replaceFreeApps(value: TopApps)

    suspend fun replacePaidApps(value: TopApps)
}