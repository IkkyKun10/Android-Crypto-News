package org.riezki.cryptonews.crypto.data.dto


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import androidx.annotation.Keep

@Keep
@Serializable
data class CryptoNewsDto(
    @SerialName("Data")
    val `data`: List<Data>? = null,
    @SerialName("HasWarning")
    val hasWarning: Boolean? = null,
    @SerialName("Message")
    val message: String? = null,
    @SerialName("RateLimit")
    val rateLimit: RateLimit? = null,
    @SerialName("Type")
    val type: Int? = null
)

@Keep
@Serializable
data class Data(
    @SerialName("body")
    val body: String? = null,
    @SerialName("categories")
    val categories: String? = null,
    @SerialName("downvotes")
    val downvotes: String? = null,
    @SerialName("guid")
    val guid: String? = null,
    @SerialName("id")
    val id: String? = null,
    @SerialName("imageurl")
    val imageurl: String? = null,
    @SerialName("lang")
    val lang: String? = null,
    @SerialName("published_on")
    val publishedOn: Int? = null,
    @SerialName("source")
    val source: String? = null,
    @SerialName("source_info")
    val sourceInfo: SourceInfo? = null,
    @SerialName("tags")
    val tags: String? = null,
    @SerialName("title")
    val title: String? = null,
    @SerialName("upvotes")
    val upvotes: String? = null,
    @SerialName("url")
    val url: String? = null
)

@Keep
@Serializable
data class SourceInfo(
    @SerialName("img")
    val img: String? = null,
    @SerialName("lang")
    val lang: String? = null,
    @SerialName("name")
    val name: String? = null
)

@Keep
@Serializable
class RateLimit
