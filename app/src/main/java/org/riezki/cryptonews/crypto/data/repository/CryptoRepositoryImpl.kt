package org.riezki.cryptonews.crypto.data.repository

import org.riezki.cryptonews.core.domain.AppResult
import org.riezki.cryptonews.core.domain.DataError
import org.riezki.cryptonews.core.domain.map
import org.riezki.cryptonews.crypto.data.mapper.toDomain
import org.riezki.cryptonews.crypto.data.network.CryptoRemoteDataSource
import org.riezki.cryptonews.crypto.data.network.CryptoWebSocketDataSource
import org.riezki.cryptonews.crypto.domain.CryptoRepository
import org.riezki.cryptonews.crypto.domain.model.CryptoNewsList
import org.riezki.cryptonews.crypto.domain.model.TopCryptocurrencies
import javax.inject.Inject

/**
 * @author riezky maisyar
 */

class CryptoRepositoryImpl @Inject constructor(
    private val remoteDataSource: CryptoRemoteDataSource,
    private val wsDataSource: CryptoWebSocketDataSource,
) : CryptoRepository {

    override suspend fun getTopCryptocurrencies(
        limit: Int,
        targetSymbol: String
    ): AppResult<TopCryptocurrencies, DataError.Remote> {
        return remoteDataSource
            .getTopCryptocurrencies(limit, targetSymbol)
            .map {
                it.toDomain(targetSymbol)
            }
    }

    override suspend fun getCryptoNews(
        categories: String?,
        excludeCategories: String?,
        sources: String?,
        language: String
    ): AppResult<CryptoNewsList, DataError.Remote> {
        return remoteDataSource
            .getCryptoNews(
                language = language,
                categories = categories,
                excludeCategories = excludeCategories,
                sources = sources
            )
            .map { dto -> dto.toDomain() }
    }

    override fun getLiveCoinStream(
        action: String,
        subs: List<String>
    ) = wsDataSource.connectAndListen(action, subs)
}