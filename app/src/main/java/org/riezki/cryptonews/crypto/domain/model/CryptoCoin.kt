package org.riezki.cryptonews.crypto.domain.model

/**
 *
 * @author riezky maisyar
 */
data class CryptoCoin(
    val id: String,
    val name: String,
    val fullName: String,
    val symbol: String,
    val imageUrl: String,
    val algorithm: String?,
    val proofType: String?,
    val maxSupply: Double?,
    val marketData: CoinMarketData
)

data class CoinMarketData(
    val price: Double,
    val priceFormatted: String,
    val marketCap: Double,
    val marketCapFormatted: String,
    val volume24h: Double,
    val volume24hFormatted: String,
    val change24h: Double,
    val changePercent24h: Double,
    val changePercent24hFormatted: String,
    val supply: Double,
    val circulatingSupply: Double,
    val high24h: Double,
    val low24h: Double
)


data class TopCryptocurrencies(
    val coins: List<CryptoCoin>,
    val totalCount: Int
)