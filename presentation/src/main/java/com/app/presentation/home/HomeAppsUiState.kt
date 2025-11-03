package com.app.presentation.home

data class HomeAppsUiState(
    val freeApps: List<AppItemUi> = emptyList(),
    val paidApps: List<AppItemUi> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)