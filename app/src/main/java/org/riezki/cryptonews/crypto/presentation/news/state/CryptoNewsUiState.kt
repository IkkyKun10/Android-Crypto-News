package org.riezki.cryptonews.crypto.presentation.news.state

import org.riezki.cryptonews.crypto.domain.model.CryptoNewsList

/**
 * @author riezky maisyar
 */

data class CryptoNewsUiState(
    val isLoading: Boolean = false,
    val newsData: CryptoNewsList? = null,
    val error: String? = null
)