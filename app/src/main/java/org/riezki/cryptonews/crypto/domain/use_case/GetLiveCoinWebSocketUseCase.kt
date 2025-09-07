package org.riezki.cryptonews.crypto.domain.use_case

import org.riezki.cryptonews.crypto.domain.CryptoRepository
import javax.inject.Inject

/**
 * @author riezky maisyar
 */

class GetLiveCoinWebSocketUseCase @Inject constructor(
    private val repository: CryptoRepository
) {
    operator fun invoke(
        action: String,
        subs: List<String>
    ) = repository.getLiveCoinStream(action, subs)
}