package org.riezki.cryptonews.crypto.presentation.list_coin.state

import org.riezki.cryptonews.crypto.domain.model.TopCryptocurrencies

/**
 * @author riezky maisyar
 */

data class CryptoUiState(
    val isLoading: Boolean = false,
    val cryptoData: TopCryptocurrencies? = null,
    val error: String? = null
)