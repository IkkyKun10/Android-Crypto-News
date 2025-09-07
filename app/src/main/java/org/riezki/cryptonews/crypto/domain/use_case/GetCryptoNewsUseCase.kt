package org.riezki.cryptonews.crypto.domain.use_case

import org.riezki.cryptonews.core.domain.AppResult
import org.riezki.cryptonews.core.domain.DataError
import org.riezki.cryptonews.crypto.domain.CryptoRepository
import org.riezki.cryptonews.crypto.domain.model.CryptoNewsList
import javax.inject.Inject

/**
 * @author riezky maisyar
 */

class GetCryptoNewsUseCase @Inject constructor(
    private val cryptoRepository: CryptoRepository
) {

    suspend operator fun invoke(
        categories: String? = null,
        excludeCategories: String? = null,
        sources: String? = null,
        language: String = "EN"
    ): AppResult<CryptoNewsList, DataError.Remote> {
        return cryptoRepository.getCryptoNews(categories, excludeCategories, sources, language)
    }
}