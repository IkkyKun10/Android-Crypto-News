package org.riezki.cryptonews.crypto.presentation.live_coins.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import org.riezki.cryptonews.R
import org.riezki.cryptonews.crypto.domain.model.LiveCoinEvent
import org.riezki.cryptonews.crypto.presentation.live_coins.component.LiveCoinItem


/**
 * @author riezky maisyar
 */

@Composable
fun LiveCoinsScreen(
    modifier: Modifier = Modifier,
    uiState: List<LiveCoinEvent.TradeTick> = emptyList(),
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(PaddingValues(16.dp))
    ) {

        when {
            uiState.isNotEmpty() -> {
                LazyColumn(
                    contentPadding = PaddingValues(vertical = 8.dp),
                    verticalArrangement = Arrangement.Top
                ) {
                   items(
                       uiState,
                       key = { it.id ?: 0 }
                   ) { trade ->
                       LiveCoinItem(state = trade)
                   }
                }
            }

            else -> {
                Text(
                    text = stringResource(R.string.no_news),
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.align(Alignment.Center)
                )
            }
        }
    }
}