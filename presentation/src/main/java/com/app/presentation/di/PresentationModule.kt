package com.app.presentation.di

import com.app.presentation.home.HomeViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val presentationModule = module {

    viewModel {
        HomeViewModel(
            appStoreRepository = get(),
            remoteAppsDataSource = get()
        )
    }
}