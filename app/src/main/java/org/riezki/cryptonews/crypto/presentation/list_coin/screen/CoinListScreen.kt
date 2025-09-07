package org.riezki.cryptonews.crypto.presentation.list_coin.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.pullrefresh.PullRefreshIndicator
import androidx.compose.material.pullrefresh.pullRefresh
import androidx.compose.material.pullrefresh.rememberPullRefreshState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import org.riezki.cryptonews.R
import org.riezki.cryptonews.crypto.presentation.list_coin.component.CoinListItem
import org.riezki.cryptonews.crypto.presentation.list_coin.state.CryptoUiState

/**
 * @author riezky maisyar
 */
@OptIn(ExperimentalMaterialApi::class)
@Composable
fun CoinListScreen(
    modifier: Modifier = Modifier,
    uiState: CryptoUiState,
    onClicked: (String) -> Unit,
    onRefresh: (() -> Unit)? = null
) {
    val refreshing = uiState.isLoading
    val pullRefreshState = rememberPullRefreshState(
        refreshing = refreshing,
        onRefresh = { onRefresh?.invoke() }
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .pullRefresh(pullRefreshState)
    ) {
        PullRefreshIndicator(
            refreshing = refreshing,
            state = pullRefreshState,
            modifier = Modifier.align(Alignment.TopCenter)
        )
        when {
            uiState.cryptoData?.coins?.isNotEmpty() == true -> {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(
                        uiState.cryptoData.coins,
                        key = { it.id }
                    ) { coin ->
                        CoinListItem(
                            coin = coin,
                            onClick = { onClicked(coin.symbol) }
                        )
                    }
                }
            }
            else -> {
                Text(
                    text = stringResource(R.string.no_data),
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.align(Alignment.Center)
                )
            }
        }
    }
}