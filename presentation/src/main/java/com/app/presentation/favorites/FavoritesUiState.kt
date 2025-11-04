package com.app.presentation.favorites

import com.app.presentation.common.AppItemUi

data class FavoritesUiState(
    val apps: List<AppItemUi> = emptyList(),
    val isLoading: Boolean = true,
    val errorMessage: String? = null
)