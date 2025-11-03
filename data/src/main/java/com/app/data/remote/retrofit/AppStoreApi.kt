package com.app.data.remote.retrofit

import com.app.data.remote.entities.TopAppsDto
import retrofit2.http.GET

interface AppStoreApi {

    @GET("api/v2/us/apps/top-free/10/apps.json")
    suspend fun topFreeApps(): TopAppsDto

    @GET("api/v2/us/apps/top-paid/25/apps.json")
    suspend fun topPaidApps(): TopAppsDto
}