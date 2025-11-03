package com.app.data.di

import com.app.data.local.ILocalAppsDataStore
import com.app.data.local.room.RoomAppsStoreDatabase
import com.app.data.local.room.RoomLocalAppsDataStore
import org.koin.dsl.module

val dataModule = module {
    single { RoomAppsStoreDatabase.getInstance(context = get()) }

    single<ILocalAppsDataStore> {
        RoomLocalAppsDataStore(dataBase = get())
    }
}