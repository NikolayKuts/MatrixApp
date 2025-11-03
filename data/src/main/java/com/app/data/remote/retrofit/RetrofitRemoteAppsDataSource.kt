package com.app.data.remote.retrofit

import com.app.data.remote.IAppsService
import com.app.domain.dataSources.IRemoteAppsDataSource
import com.app.data.remote.toDomainEntities
import com.app.domain.entities.AppType
import com.app.domain.entities.TopApps

class RetrofitRemoteAppsDataSource(
    service: IAppsService,
) : IRemoteAppsDataSource {

    private val client = service.getClient()

    override suspend fun fetchFreeApps(): TopApps {
        return client.topFreeApps().toDomainEntities(type = AppType.Free)
    }

    override suspend fun fetchPaidApps(): TopApps {
        return client.topPaidApps().toDomainEntities(type = AppType.Paid)
    }
}