package com.app.presentation.di

import com.app.presentation.home.HomeViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val presentationModule = module {

    viewModel {
        HomeViewModel(
            fetchFreeAppsUseCase = get(),
            fetchPaidAppsUseCase = get(),
            updateFavoriteStatusUseCase = get(),
            refreshFreeAppsUseCase = get(),
            refreshPaidAppsUseCase = get()
        )
    }
}