package org.riezki.cryptonews.crypto.domain.use_case

import org.riezki.cryptonews.core.domain.AppResult
import org.riezki.cryptonews.core.domain.DataError
import org.riezki.cryptonews.crypto.domain.CryptoRepository
import org.riezki.cryptonews.crypto.domain.model.TopCryptocurrencies
import javax.inject.Inject

/**
 * @author riezky maisyar
 */
class GetTopCryptocurrenciesUseCase @Inject constructor(
    private val cryptoRepository: CryptoRepository
) {

    suspend operator fun invoke(
        limit: Int = 50,
        targetSymbol: String = "USD"
    ): AppResult<TopCryptocurrencies, DataError.Remote> {
        return cryptoRepository.getTopCryptocurrencies(limit, targetSymbol)
    }
}