package org.riezki.cryptonews.crypto.data.network

import io.ktor.client.HttpClient
import io.ktor.client.request.get
import org.riezki.cryptonews.core.data.safeCall
import org.riezki.cryptonews.core.domain.AppResult
import org.riezki.cryptonews.core.domain.DataError
import org.riezki.cryptonews.crypto.data.dto.CryptoNewsDto
import org.riezki.cryptonews.crypto.data.dto.TopListCoinDto
import javax.inject.Inject
import javax.inject.Singleton

/**
 *
 * @author riezky maisyar
 */

@Singleton
class CryptoRemoteDataSource @Inject constructor(
    private val httpClient: HttpClient
) {
    suspend fun getTopCryptocurrencies(
        limit: Int = 50,
        targetSymbol: String
    ): AppResult<TopListCoinDto, DataError.Remote> {
        return safeCall<TopListCoinDto> {
            httpClient.get("data/top/totaltoptiervolfull") {
                url {
                    parameters.append("limit", limit.toString())
                    parameters.append("tsym", targetSymbol)
                }
            }
        }
    }

    suspend fun getCryptoNews(
        language: String = "EN",
        categories: String? = null,
        excludeCategories: String? = null,
        sources: String? = null
    ): AppResult<CryptoNewsDto, DataError.Remote> {
        return safeCall<CryptoNewsDto> {
            httpClient.get("data/v2/news/") {
                url {
                    parameters.append("lang", language)
                    if (!categories.isNullOrBlank()) parameters.append("categories", categories)
                    if (!excludeCategories.isNullOrBlank()) parameters.append("excludeCategories", excludeCategories)
                    if (!sources.isNullOrBlank()) parameters.append("sources", sources)
                }
            }
        }
    }
}