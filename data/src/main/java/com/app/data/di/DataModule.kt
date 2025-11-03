package com.app.data.di

import com.app.domain.dataSources.ILocalAppsDataSource
import com.app.data.local.room.RoomAppsStoreDatabase
import com.app.data.local.room.RoomLocalAppsDataSource
import com.app.data.remote.IAppsService
import com.app.domain.dataSources.IRemoteAppsDataSource
import com.app.data.remote.retrofit.RetrofitRemoteAppsDataSource
import com.app.data.remote.retrofit.RetrofitAppsService
import org.koin.dsl.module

val dataModule = module {
    single { RoomAppsStoreDatabase.getInstance(context = get()) }

    single<ILocalAppsDataSource> {
        RoomLocalAppsDataSource(dataBase = get())
    }

    single<IAppsService> { RetrofitAppsService }

    single<IRemoteAppsDataSource> {
        RetrofitRemoteAppsDataSource(service = get())
    }
}