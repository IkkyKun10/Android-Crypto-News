package org.riezki.cryptonews.app.route

import kotlinx.serialization.Serializable

/**
 * @author riezky maisyar
 */

@Serializable
sealed interface Route {

    @Serializable
    data class NewsRoute(val category: String)

    @Serializable
    data object ListCoinRoute

    @Serializable
    data object LiveCoinRoute
}