package org.riezki.cryptonews.crypto.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * @author riezky maisyar
 */

@Serializable
data class TopListCoinDto(
    @SerialName("Message")
    val message: String,

    @SerialName("Type")
    val type: Int,

    @SerialName("MetaData")
    val metaData: MetaData? = null,

    @SerialName("Data")
    val data: List<CoinData> = emptyList(),

    @SerialName("HasWarning")
    val hasWarning: Boolean = false
)

@Serializable
data class MetaData(
    @SerialName("Count") val count: Int
)

@Serializable
data class CoinData(
    @SerialName("CoinInfo")
    val coinInfo: CoinInfo,
    @SerialName("RAW")
    val raw: Map<String, RawCurrency> = emptyMap(),
    @SerialName("DISPLAY")
    val display: Map<String, DisplayCurrency> = emptyMap()
)

@Serializable
data class CoinInfo(
    @SerialName("Id")
    val id: String,
    @SerialName("Name")
    val name: String,
    @SerialName("FullName")
    val fullName: String,
    @SerialName("Internal")
    val internal: String? = null,
    @SerialName("ImageUrl")
    val imageUrl: String? = null,
    @SerialName("Url")
    val url: String? = null,
    @SerialName("Algorithm")
    val algorithm: String? = null,
    @SerialName("ProofType")
    val proofType: String? = null,
    @SerialName("Rating")
    val rating: Rating? = null,
    @SerialName("NetHashesPerSecond")
    val netHashesPerSecond: Double? = null,
    @SerialName("BlockNumber")
    val blockNumber: Long? = null,
    @SerialName("BlockTime")
    val blockTime: Double? = null,
    @SerialName("BlockReward")
    val blockReward: Double? = null,
    @SerialName("AssetLaunchDate")
    val assetLaunchDate: String? = null,
    @SerialName("MaxSupply")
    val maxSupply: Double? = null,
    @SerialName("Type")
    val type: Int? = null,
    @SerialName("DocumentType")
    val documentType: String? = null
)

@Serializable
data class Rating(
    @SerialName("Weiss")
    val weiss: WeissRating? = null
)

@Serializable
data class WeissRating(
    @SerialName("Rating")
    val rating: String? = null,
    @SerialName("TechnologyAdoptionRating")
    val technologyAdoptionRating: String? = null,
    @SerialName("MarketPerformanceRating")
    val marketPerformanceRating: String? = null
)

@Serializable
data class RawCurrency(
    @SerialName("TYPE")
    val type: String? = null,
    @SerialName("MARKET")
    val market: String? = null,
    @SerialName("FROMSYMBOL")
    val fromSymbol: String? = null,
    @SerialName("TOSYMBOL")
    val toSymbol: String? = null,
    @SerialName("FLAGS") val
    flags: String? = null,
    @SerialName("LASTMARKET")
    val lastMarket: String? = null,
    @SerialName("MEDIAN")
    val median: Double? = null,
    @SerialName("PRICE")
    val price: Double? = null,
    @SerialName("LASTUPDATE")
    val lastUpdate: Long? = null,
    @SerialName("LASTVOLUME")
    val lastVolume: Double? = null,
    @SerialName("LASTVOLUMETO")
    val lastVolumeTo: Double? = null,
    @SerialName("VOLUMEHOUR")
    val volumeHour: Double? = null,
    @SerialName("VOLUMEHOURTO")
    val volumeHourTo: Double? = null,
    @SerialName("OPENHOUR")
    val openHour: Double? = null,
    @SerialName("HIGHHOUR")
    val highHour: Double? = null,
    @SerialName("LOWHOUR")
    val lowHour: Double? = null,
    @SerialName("VOLUMEDAY")
    val volumeDay: Double? = null,
    @SerialName("VOLUMEDAYTO")
    val volumeDayTo: Double? = null,
    @SerialName("OPENDAY")
    val openDay: Double? = null,
    @SerialName("HIGHDAY")
    val highDay: Double? = null,
    @SerialName("LOWDAY")
    val lowDay: Double? = null,
    @SerialName("VOLUME24HOUR")
    val volume24Hour: Double? = null,
    @SerialName("VOLUME24HOURTO")
    val volume24HourTo: Double? = null,
    @SerialName("OPEN24HOUR")
    val open24Hour: Double? = null,
    @SerialName("HIGH24HOUR")
    val high24Hour: Double? = null,
    @SerialName("LOW24HOUR")
    val low24Hour: Double? = null,
    @SerialName("CHANGE24HOUR")
    val change24Hour: Double? = null,
    @SerialName("CHANGEPCT24HOUR")
    val changePct24Hour: Double? = null,
    @SerialName("LASTTRADEID")
    val lastTradeId: String? = null,
    @SerialName("SUPPLY")
    val supply: Double? = null,
    @SerialName("MKTCAP")
    val mktCap: Double? = null,
    @SerialName("TOTALVOLUME24H")
    val totalVolume24H: Double? = null,
    @SerialName("IMAGEURL")
    val imageUrl: String? = null,
)

@Serializable
data class DisplayCurrency(
    @SerialName("FROMSYMBOL")
    val fromSymbol: String? = null,
    @SerialName("TOSYMBOL")
    val toSymbol: String? = null,
    @SerialName("MARKET")
    val market: String? = null,
    @SerialName("LASTMARKET")
    val lastMarket: String? = null,
    @SerialName("PRICE")
    val price: String? = null,
    @SerialName("LASTUPDATE")
    val lastUpdate: String? = null,
    @SerialName("VOLUME24HOUR")
    val volume24Hour: String? = null,
    @SerialName("MKTCAP")
    val mktCap: String? = null,
    @SerialName("SUPPLY")
    val supply: String? = null,
    @SerialName("IMAGEURL")
    val imageUrl: String? = null
)