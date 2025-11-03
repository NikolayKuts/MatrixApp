package com.app.presentation.home

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.domain.dataSources.IRemoteAppsDataSource
import com.app.domain.entities.AppType
import com.app.domain.entities.TopApps
import com.app.domain.repositories.IAppStoreRepository
import com.app.presentation.home.AppItemUi.Companion.toUi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch

class HomeViewModel(
    private val appStoreRepository: IAppStoreRepository,
    private val remoteAppsDataSource: IRemoteAppsDataSource,
) : ViewModel() {

    private val mutableUiState: MutableStateFlow<HomeAppsUiState> =
        MutableStateFlow(HomeAppsUiState(isLoading = true))
    val uiState: StateFlow<HomeAppsUiState> = mutableUiState

    init {
        observeApps()
    }

    private fun observeApps() {
        viewModelScope.launch {
            val freeApps = flow<TopApps> { emit(remoteAppsDataSource.fetchFreeApps()) }
            val paidApps = flow<TopApps> { emit(remoteAppsDataSource.fetchPaidApps()) }

            freeApps.combine(paidApps) { freeTopApps, paidTopApps ->
                Log.d("TAG", "observeApps: freeTopApps = $freeTopApps, paidTopApps = $paidTopApps")
//            appStoreRepository.fetchFreeApps()
//                .combine(appStoreRepository.fetchPaidApps()) { freeTopApps, paidTopApps ->
                    val freeAppsUi = freeTopApps.apps.map { it.toUi(type = AppType.Free) }
                    val paidAppsUi = paidTopApps.apps.map { it.toUi(type = AppType.Paid) }

                    HomeAppsUiState(
                        freeApps = freeAppsUi,
                        paidApps = paidAppsUi,
                        isLoading = false
                    )
                }
                .catch { throwable ->
                    mutableUiState.value = HomeAppsUiState(
                        isLoading = false,
                        errorMessage = throwable.message
                    )
                }
                .collect { state ->
                    mutableUiState.value = state
                }
        }
    }

    fun onFavoriteClicked(appItemUi: AppItemUi) {
        val currentState = mutableUiState.value

        fun List<AppItemUi>.toggle(appItemUi: AppItemUi): List<AppItemUi> =
            map { item ->
                if (item.id == appItemUi.id) {
                    item.copy(isFavorite = !item.isFavorite)
                } else {
                    item
                }
            }

        val newState = currentState.copy(
            freeApps = currentState.freeApps.toggle(appItemUi),
            paidApps = currentState.paidApps.toggle(appItemUi)
        )
        mutableUiState.value = newState
    }
}
