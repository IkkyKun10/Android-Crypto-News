package org.riezki.cryptonews.crypto.presentation.list_coin

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.riezki.cryptonews.core.domain.AppResult
import org.riezki.cryptonews.crypto.domain.use_case.GetTopCryptocurrenciesUseCase
import org.riezki.cryptonews.crypto.presentation.AppEvent
import org.riezki.cryptonews.crypto.presentation.list_coin.state.CryptoUiState
import javax.inject.Inject

/**
 *
 * @author riezky maisyar
 */
@HiltViewModel
class CryptoViewModel @Inject constructor(
    private val getTopCryptocurrenciesUseCase: GetTopCryptocurrenciesUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(CryptoUiState())
    val uiState: StateFlow<CryptoUiState> = _uiState.asStateFlow()

    fun onEvent(event: AppEvent.CoinListEvent) {
        when (event) {
            AppEvent.CoinListEvent.OnPullRefresh -> {
                loadTopCryptocurrencies()
            }
        }
    }

    fun loadTopCryptocurrencies(
        limit: Int = 50,
        targetSymbol: String = "USD"
    ) = viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)

            when (val result = getTopCryptocurrenciesUseCase(limit, targetSymbol)) {
                is AppResult.Success -> {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        cryptoData = result.data,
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

    init {
        loadTopCryptocurrencies()
    }
}