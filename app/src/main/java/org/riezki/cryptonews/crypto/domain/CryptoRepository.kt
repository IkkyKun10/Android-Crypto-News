package org.riezki.cryptonews.crypto.domain

import kotlinx.coroutines.flow.Flow
import org.riezki.cryptonews.core.domain.AppResult
import org.riezki.cryptonews.core.domain.DataError
import org.riezki.cryptonews.crypto.domain.model.CryptoNewsList
import org.riezki.cryptonews.crypto.domain.model.LiveCoinEvent
import org.riezki.cryptonews.crypto.domain.model.TopCryptocurrencies

/**
 *
 * @author riezky maisyar
 */
interface CryptoRepository {

    fun getLiveCoinStream(
        action: String,
        subs: List<String>
    ): Flow<LiveCoinEvent>

    suspend fun getTopCryptocurrencies(
        limit: Int = 50,
        targetSymbol: String = "USD"
    ): AppResult<TopCryptocurrencies, DataError.Remote>

    suspend fun getCryptoNews(
        categories: String? = null,
        excludeCategories: String? = null,
        sources: String? = null,
        language: String = "EN"
    ): AppResult<CryptoNewsList, DataError.Remote>
}