package com.app.presentation.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.domain.useCases.FetchFreeAppsUseCase
import com.app.domain.useCases.FetchPaidAppsUseCase
import com.app.domain.useCases.UpdateFavoriteStatusUseCase
import com.app.presentation.common.AppItemUi
import com.app.presentation.common.AppItemUi.Companion.toUi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

class FavoritesViewModel(
    private val fetchFreeAppsUseCase: FetchFreeAppsUseCase,
    private val fetchPaidAppsUseCase: FetchPaidAppsUseCase,
    private val updateFavoriteStatusUseCase: UpdateFavoriteStatusUseCase
) : ViewModel() {

    private val mutableUiState = MutableStateFlow(FavoritesUiState())
    val uiState = mutableUiState.asStateFlow()

    init {
        observeFavorites()
    }

    fun onFavoriteClicked(appItemUi: AppItemUi) {
        val newFavorite = !appItemUi.isFavorite
        viewModelScope.launch {
            updateFavoriteStatusUseCase(
                appId = appItemUi.id,
                isFavorite = newFavorite
            )
        }
    }

    private fun observeFavorites() {
        viewModelScope.launch {
            fetchFreeAppsUseCase()
                .combine(fetchPaidAppsUseCase()) { freeTopApps, paidTopApps ->
                    val freeAppsUi = freeTopApps.apps.map { it.toUi(type = it.type) }
                    val paidAppsUi = paidTopApps.apps.map { it.toUi(type = it.type) }

                    (freeAppsUi + paidAppsUi).filter { it.isFavorite }
                }
                .catch { throwable ->
                    mutableUiState.value = FavoritesUiState(
                        isLoading = false,
                        errorMessage = throwable.message
                    )
                }
                .collect { favorites ->
                    mutableUiState.value = FavoritesUiState(
                        apps = favorites,
                        isLoading = false
                    )
                }
        }
    }
}