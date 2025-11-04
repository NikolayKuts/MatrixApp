package com.app.presentation.home

import com.app.presentation.common.AppItemUi

data class HomeAppsUiState(
    val freeApps: List<AppItemUi> = emptyList(),
    val paidApps: List<AppItemUi> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)