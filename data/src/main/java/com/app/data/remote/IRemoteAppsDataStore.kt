package com.app.data.remote

import com.app.domain.entities.TopApps

interface IRemoteAppsDataStore {

    suspend fun fetchFreeApps(): TopApps

    suspend fun fetchPaidApps(): TopApps
}