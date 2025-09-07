package org.riezki.cryptonews.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Stream
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import dagger.hilt.android.AndroidEntryPoint
import org.riezki.cryptonews.R
import org.riezki.cryptonews.app.route.Route
import org.riezki.cryptonews.core.presentation.ui.theme.CryptoNewsTheme
import org.riezki.cryptonews.crypto.presentation.AppEvent
import org.riezki.cryptonews.crypto.presentation.list_coin.CryptoViewModel
import org.riezki.cryptonews.crypto.presentation.list_coin.screen.CoinListScreen
import org.riezki.cryptonews.crypto.presentation.live_coins.LiveCoinsViewModel
import org.riezki.cryptonews.crypto.presentation.live_coins.screen.LiveCoinsScreen
import org.riezki.cryptonews.crypto.presentation.news.screen.NewsCoinsScreen

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CryptoNewsTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    NavHost(
                        navController = navController,
                        startDestination = Route.ListCoinRoute,
                    ) {
                        composable<Route.ListCoinRoute> {
                            val viewModel = hiltViewModel<CryptoViewModel>()
                            val uiState by viewModel.uiState.collectAsStateWithLifecycle()

                            val snackbarHostState = remember { SnackbarHostState() }

                            LaunchedEffect(uiState.error) {
                                uiState.error?.let { snackbarHostState.showSnackbar(it) }
                            }

                            Scaffold(
                                modifier = Modifier
                                    .fillMaxSize(),
                                topBar = {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(vertical = 12.dp)
                                            .padding(top = 24.dp)
                                    ) {
                                        Text(
                                            text = stringResource(R.string.toplist),
                                            style = MaterialTheme.typography.headlineLarge,
                                            modifier = Modifier.align(Alignment.Center)
                                        )
                                    }
                                },
                                floatingActionButton = {
                                    Card(
                                        colors = CardDefaults.cardColors(
                                            containerColor = Color.Green.copy(alpha = 0.8f)
                                        )
                                    ) {
                                        IconButton(
                                            onClick = {
                                                navController.navigate(Route.LiveCoinRoute) {
                                                    launchSingleTop = true
                                                }
                                            }
                                        ) {
                                            Icon(
                                                imageVector = Icons.Filled.Stream,
                                                contentDescription = stringResource(R.string.live_updates),
                                            )

                                        }
                                    }
                                },
                                snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
                            ) { innerPadding ->
                                CoinListScreen(
                                    modifier = Modifier
                                        .padding(innerPadding),
                                    uiState = uiState,
                                    onClicked = { category ->
                                        navController
                                            .navigate(Route.NewsRoute(category)) {
                                                launchSingleTop = true
                                            }
                                        },
                                    onRefresh = {
                                        viewModel.onEvent(AppEvent.CoinListEvent.OnPullRefresh)
                                    }
                                )
                            }
                        }
                        composable<Route.LiveCoinRoute> {
                            val viewModel = hiltViewModel<LiveCoinsViewModel>()
                            val uiState by viewModel.state.collectAsStateWithLifecycle()

                            Column {
                                Spacer(Modifier.height(16.dp))
                                Text(
                                    text = stringResource(R.string.live_updates_coins),
                                    style = MaterialTheme.typography.headlineLarge,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(top = 24.dp)
                                        .align(Alignment.CenterHorizontally),
                                    textAlign = TextAlign.Center
                                )
                                Spacer(Modifier.height(8.dp))
                                LiveCoinsScreen(
                                    modifier = Modifier,
                                    uiState = uiState
                                )
                            }
                        }

                        composable<Route.NewsRoute> {
                            NewsCoinsScreen(
                                modifier = Modifier,
                                viewModel = hiltViewModel()
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CryptoNewsTheme {
    }
}