package org.riezki.cryptonews.crypto.presentation.news

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.riezki.cryptonews.app.route.Route
import org.riezki.cryptonews.core.domain.AppResult
import org.riezki.cryptonews.crypto.domain.use_case.GetCryptoNewsUseCase
import org.riezki.cryptonews.crypto.presentation.AppEvent
import org.riezki.cryptonews.crypto.presentation.news.state.CryptoNewsUiState
import javax.inject.Inject

/**
 * @author riezky maisyar
 */
@HiltViewModel
class CryptoNewsViewModel @Inject constructor(
    private val getCryptoNewsUseCase: GetCryptoNewsUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val category = savedStateHandle.toRoute<Route.NewsRoute>().category

    private val _uiState = MutableStateFlow(CryptoNewsUiState())
    val uiState: StateFlow<CryptoNewsUiState> = _uiState.asStateFlow()

    fun onEvent(event: AppEvent.NewsEvent) {
        when (event) {
            AppEvent.NewsEvent.OnPullRefresh -> {
                refresh()
            }
        }
    }

    fun loadCryptoNews(
        categories: String? /*= "ETH"*/,
        excludeCategories: String? = null,
        sources: String? = null,
        language: String = "EN"
    ) = viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)

            when (val result = getCryptoNewsUseCase(categories, excludeCategories, sources, language)) {
                is AppResult.Success -> {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        newsData = result.data,
                        error = null
                    )
                }

                is AppResult.Error -> {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = result.error.toString()
                    )
                }
            }
        }

    fun refresh() {
        loadCryptoNews(categories = category, language = "EN")
    }

    init {
        refresh()
    }
}