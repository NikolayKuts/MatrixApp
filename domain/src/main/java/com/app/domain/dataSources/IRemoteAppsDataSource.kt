package com.app.domain.dataSources

import com.app.domain.entities.TopApps

interface IRemoteAppsDataSource {

    suspend fun fetchFreeApps(): TopApps

    suspend fun fetchPaidApps(): TopApps
}