package com.app.presentation.home

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.domain.useCases.FetchFreeAppsUseCase
import com.app.domain.useCases.FetchPaidAppsUseCase
import com.app.domain.useCases.RefreshFreeAppsUseCase
import com.app.domain.useCases.RefreshPaidAppsUseCase
import com.app.domain.useCases.UpdateFavoriteStatusUseCase
import com.app.presentation.common.AppItemUi
import com.app.presentation.common.AppItemUi.Companion.toUi
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

class HomeViewModel(
    private val fetchFreeAppsUseCase: FetchFreeAppsUseCase,
    private val fetchPaidAppsUseCase: FetchPaidAppsUseCase,
    private val updateFavoriteStatusUseCase: UpdateFavoriteStatusUseCase,
    private val refreshFreeAppsUseCase: RefreshFreeAppsUseCase,
    private val refreshPaidAppsUseCase: RefreshPaidAppsUseCase,
) : ViewModel() {

    private val mutableUiState = MutableStateFlow(value = HomeAppsUiState(isLoading = true))
    val uiState = mutableUiState.asStateFlow()

    init {
        observeApps()
        launchRefreshInParallel()
    }

    fun onFavoriteClicked(appItemUi: AppItemUi) {
        val newFavoriteValue = !appItemUi.isFavorite

        viewModelScope.launch {
            updateFavoriteStatusUseCase(
                appId = appItemUi.id,
                isFavorite = newFavoriteValue
            )
        }
    }

    private fun observeApps() {
        viewModelScope.launch() {
            fetchFreeAppsUseCase.invoke()
                .combine(fetchPaidAppsUseCase.invoke()) { freeTopApps, paidTopApps ->
                    val freeAppsUi = freeTopApps.apps.map { it.toUi(type = it.type) }
                    val paidAppsUi = paidTopApps.apps.map { it.toUi(type = it.type) }

                    HomeAppsUiState(
                        freeApps = freeAppsUi,
                        paidApps = paidAppsUi,
                        isLoading = false
                    )
                }.catch { throwable ->
                    mutableUiState.value = HomeAppsUiState(
                        isLoading = false,
                        errorMessage = throwable.message
                    )
                }.collect { state ->
                    mutableUiState.value = state
                }
        }
    }

    private fun launchRefreshInParallel() {
        val handle = CoroutineExceptionHandler { _, throwable ->
            Log.e("TAG", "launchRefreshInParallel: exception: $throwable")
        }

        viewModelScope.launch(handle) {
            refreshFreeAppsUseCase.invoke()
            refreshPaidAppsUseCase.invoke()
        }
    }
}
