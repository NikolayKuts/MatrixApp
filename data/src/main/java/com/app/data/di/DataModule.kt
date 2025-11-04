package com.app.data.di

import com.app.data.AppStoreRepository
import com.app.data.local.room.RoomAppsStoreDatabase
import com.app.data.local.room.RoomLocalAppsDataSource
import com.app.data.remote.IAppsService
import com.app.data.remote.retrofit.RetrofitAppsService
import com.app.data.remote.retrofit.RetrofitRemoteAppsDataSource
import com.app.domain.dataSources.ILocalAppsDataSource
import com.app.domain.dataSources.IRemoteAppsDataSource
import com.app.domain.repositories.IAppStoreRepository
import com.app.domain.useCases.FetchFreeAppsUseCase
import com.app.domain.useCases.FetchPaidAppsUseCase
import com.app.domain.useCases.RefreshFreeAppsUseCase
import com.app.domain.useCases.RefreshPaidAppsUseCase
import com.app.domain.useCases.UpdateFavoriteStatusUseCase
import org.koin.dsl.module

val dataModule = module {
    single { RoomAppsStoreDatabase.getInstance(context = get()) }

    single<ILocalAppsDataSource> {
        RoomLocalAppsDataSource(dataBase = get())
    }

    single<IRemoteAppsDataSource> {
        RetrofitRemoteAppsDataSource(service = get())
    }

    single<IAppsService> { RetrofitAppsService }

    single<IAppStoreRepository> {
        AppStoreRepository(
            localAppDataSource = get(),
            remoteAppDataSource = get()
        )
    }

    factory { FetchFreeAppsUseCase(appStoreRepository = get()) }

    factory { FetchPaidAppsUseCase(appStoreRepository = get()) }

    factory { UpdateFavoriteStatusUseCase(appStoreRepository = get()) }

    factory { RefreshFreeAppsUseCase(appStoreRepository = get()) }

    factory { RefreshPaidAppsUseCase(appStoreRepository = get()) }
}