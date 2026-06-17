package com.example.sanityandroidclient.ui.store

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.sanityandroidclient.domain.model.Store
import com.example.sanityandroidclient.domain.usecase.GetStoresUseCase
import com.example.sanityandroidclient.domain.usecase.GetStoresUseCaseGraphQl
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface StoresUiState {
    data object Loading : StoresUiState
    data class Success(val stores: List<Store>) : StoresUiState
    data object Empty : StoresUiState
    data object Error : StoresUiState
}

@HiltViewModel
class StoreViewModel @Inject constructor(
    private val getStores: GetStoresUseCase,
    private val getStoresGraphQl: GetStoresUseCaseGraphQl,
) : ViewModel() {

    private val _uiState = MutableStateFlow<StoresUiState>(StoresUiState.Loading)
    val uiState: StateFlow<StoresUiState> = _uiState.asStateFlow()

    init {
        loadStores()
    }

    fun loadStores() {
        viewModelScope.launch {
            _uiState.value = StoresUiState.Loading
            getStores()
                .onSuccess { stores ->
                    _uiState.value = if (stores.isEmpty()) StoresUiState.Empty
                    else StoresUiState.Success(stores)
                }
                .onFailure {
                    _uiState.value = StoresUiState.Error
                }
        }
    }
}

