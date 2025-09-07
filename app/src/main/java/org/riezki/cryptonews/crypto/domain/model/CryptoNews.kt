package org.riezki.cryptonews.crypto.domain.model

import java.util.Date

/**
 *
 * @author riezky maisyar
 */
data class CryptoNewsArticle(
    val id: String,
    val title: String,
    val body: String,
    val url: String,
    val imageUrl: String?,
    val publishedDate: Date,
    val source: NewsSource,
    val categories: List<String>,
    val tags: List<String>,
    val upvotes: Int,
    val downvotes: Int,
    val language: String
)

data class NewsSource(
    val name: String,
    val imageUrl: String?,
    val language: String
)

data class CryptoNewsList(
    val articles: List<CryptoNewsArticle>,
    val totalCount: Int
)