package com.example.sanityandroidclient.ui.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.sanityandroidclient.domain.model.DashboardCard
import com.example.sanityandroidclient.domain.usecase.GetDashboardCardsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val getDashboardCardsUseCase: GetDashboardCardsUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(DashboardCardsUiState())
    val uiState: StateFlow<DashboardCardsUiState> = _uiState.asStateFlow()

    init {
        loadDashboardCards()
    }

    fun loadDashboardCards() {
        viewModelScope.launch {
            _uiState.update {
                it.copy(isLoading = true, errorMessage = null)
            }

            getDashboardCardsUseCase()
                .onSuccess { cards ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            cards = cards,
                            errorMessage = null,
                        )
                    }
                }
                .onFailure { throwable ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = throwable.message ?: "Failed to load dashboard cards",
                        )
                    }
                }
        }
    }
}

data class DashboardCardsUiState(
    val isLoading: Boolean = false,
    val cards: List<DashboardCard> = emptyList(),
    val errorMessage: String? = null,
)