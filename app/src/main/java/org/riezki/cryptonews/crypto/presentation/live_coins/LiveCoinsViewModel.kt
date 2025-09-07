package org.riezki.cryptonews.crypto.presentation.live_coins

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.riezki.cryptonews.crypto.domain.model.LiveCoinEvent
import org.riezki.cryptonews.crypto.domain.use_case.GetLiveCoinWebSocketUseCase
import javax.inject.Inject

/**
 * @author riezky maisyar
 */

@HiltViewModel
class LiveCoinsViewModel @Inject constructor(
    private val getLiveCoinWebSocketUseCase: GetLiveCoinWebSocketUseCase
) : ViewModel() {

    private val _events = MutableStateFlow<List<LiveCoinEvent.TradeTick>>(emptyList())
    val state: StateFlow<List<LiveCoinEvent.TradeTick>> = _events

    init {
        startSubscribe(subs = SUBS)
    }

    private fun startSubscribe(
        action: String = "SubAdd",
        subs: List<String>
    ) {
        viewModelScope.launch {
            getLiveCoinWebSocketUseCase(action, subs).collect { event ->
                when (event is LiveCoinEvent.TradeTick) {
                    true -> {
                        Log.i(TAG, "startSubscribe: $event")
                        _events.update { currentEvents ->
                            val filteredEvents = currentEvents.filterNot { it.id == event.id }
                            filteredEvents + event
                        }
                    }
                    false -> Log.i(TAG, "startSubscribe: $event")
                }
            }
        }
    }

    private fun unSubscribe(
        action: String = "SubRemove",
        subs: List<String>
    ) {
        viewModelScope.launch {
            getLiveCoinWebSocketUseCase(action, subs).collect { event ->
//                _events.value = _events.value + event
                Log.i("LiveCoinsViewModel", "unSubscribe: $event")
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        unSubscribe(subs = SUBS)
    }

    companion object {
        private const val TAG = "LiveCoinsViewModel"
        private val SUBS = listOf(
            "0~Coinbase~BTC~USD"
        )
    }
}