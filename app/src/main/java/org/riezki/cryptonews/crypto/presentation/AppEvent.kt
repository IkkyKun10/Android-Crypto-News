package org.riezki.cryptonews.crypto.presentation

/**
 * @author riezky maisyar
 */

sealed interface AppEvent {

    sealed class CoinListEvent : AppEvent {
        data object OnPullRefresh : CoinListEvent()
    }

    sealed class NewsEvent : AppEvent {
        data object OnPullRefresh : NewsEvent()
    }

}