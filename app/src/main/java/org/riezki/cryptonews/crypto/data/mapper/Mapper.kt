package org.riezki.cryptonews.crypto.data.mapper

import org.riezki.cryptonews.crypto.data.dto.CryptoNewsDto
import org.riezki.cryptonews.crypto.data.dto.TopListCoinDto
import org.riezki.cryptonews.crypto.data.dto.CoinData
import org.riezki.cryptonews.crypto.data.dto.Data
import org.riezki.cryptonews.crypto.domain.model.*
import java.util.Date

/**
 * Mapper utility functions for converting DTOs to domain models
 * @author riezky maisyar
 */

fun TopListCoinDto.toDomain(targetSymbol: String): TopCryptocurrencies {
    return TopCryptocurrencies(
        coins = data.mapNotNull { it.toCryptoCoinDomain(targetSymbol) },
        totalCount = metaData?.count ?: 0
    )
}

private fun CoinData.toCryptoCoinDomain(targetSymbol: String): CryptoCoin? {
    val displayData = display[targetSymbol]
    val rawData = raw[targetSymbol]

    return CryptoCoin(
        id = coinInfo.id,
        name = coinInfo.name,
        fullName = coinInfo.fullName,
        symbol = coinInfo.name,
        imageUrl = coinInfo.imageUrl?.let { "https://www.cryptocompare.com$it" } ?: "",
        algorithm = coinInfo.algorithm,
        proofType = coinInfo.proofType,
        maxSupply = coinInfo.maxSupply,
        marketData = CoinMarketData(
            price = rawData?.price ?: 0.0,
            priceFormatted = displayData?.price ?: "$0.00",
            marketCap = rawData?.mktCap ?: 0.0,
            marketCapFormatted = displayData?.mktCap ?: "$0",
            volume24h = rawData?.volume24Hour ?: 0.0,
            volume24hFormatted = displayData?.volume24Hour ?: "$0",
            change24h = rawData?.change24Hour ?: 0.0,
            changePercent24h = rawData?.changePct24Hour ?: 0.0,
            changePercent24hFormatted = "${rawData?.changePct24Hour ?: 0.0}%",
            supply = rawData?.supply ?: 0.0,
            circulatingSupply = rawData?.supply ?: 0.0,
            high24h = rawData?.high24Hour ?: 0.0,
            low24h = rawData?.low24Hour ?: 0.0
        )
    )
}

fun CryptoNewsDto.toDomain(): CryptoNewsList {
    return CryptoNewsList(
        articles = data?.mapNotNull { it.toCryptoNewsArticleDomain() } ?: emptyList(),
        totalCount = data?.size ?: 0
    )
}

private fun Data.toCryptoNewsArticleDomain(): CryptoNewsArticle? {
    if (id == null || title == null || body == null || url == null) {
        return null
    }

    return CryptoNewsArticle(
        id = id,
        title = title,
        body = body,
        url = url,
        imageUrl = imageurl,
        publishedDate = publishedOn?.let { Date(it * 1000L) } ?: Date(),
        source = NewsSource(
            name = sourceInfo?.name ?: source ?: "Unknown",
            imageUrl = sourceInfo?.img,
            language = sourceInfo?.lang ?: lang ?: "en"
        ),
        categories = categories?.split(",")?.map { it.trim() } ?: emptyList(),
        tags = tags?.split("|")?.map { it.trim() } ?: emptyList(),
        upvotes = upvotes?.toIntOrNull() ?: 0,
        downvotes = downvotes?.toIntOrNull() ?: 0,
        language = lang ?: "en"
    )
}
