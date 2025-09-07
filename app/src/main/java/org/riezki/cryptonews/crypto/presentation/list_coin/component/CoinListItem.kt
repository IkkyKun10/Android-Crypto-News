package org.riezki.cryptonews.crypto.presentation.list_coin.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import org.riezki.cryptonews.core.presentation.ui.theme.Green
import org.riezki.cryptonews.core.presentation.ui.theme.GreenLight
import org.riezki.cryptonews.core.presentation.ui.theme.Red
import org.riezki.cryptonews.core.presentation.ui.theme.RedLight
import org.riezki.cryptonews.crypto.domain.model.CryptoCoin
import java.util.Locale


/**
 * @author riezky maisyar
 */

@Composable
fun CoinListItem(
    coin: CryptoCoin,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val change = coin.marketData.change24h
    val changePercent = coin.marketData.changePercent24h
    val isUp = change >= 0
    val changePercent24h = coin.marketData.changePercent24hFormatted
        .takeIf { it.isNotBlank() }
        ?.take(5)
        ?.ifBlank { String.format(Locale.US, "%+.2f%%", changePercent) }

    val bgColor = if (isUp) Green else Red
    val accentColor = if (isUp) GreenLight else RedLight

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(bgColor)
            .padding(12.dp),
        color = Color.Transparent,
        onClick = onClick
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = coin.fullName.ifBlank { coin.name },
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = coin.symbol,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
            }

            Column(
                horizontalAlignment = Alignment.End
            ) {
                Text(
                    text = coin.marketData.priceFormatted.ifBlank { "$" + String.format(Locale.US,"%,.2f", coin.marketData.price) },
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.End
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row {
                    Text(
                        text = String.format(Locale.US,"%+.2f", change),
                        style = MaterialTheme.typography.bodySmall,
                        color = accentColor,
                        fontWeight = FontWeight.Medium
                    )

                    Text(
                        text = " ($changePercent24h%)",
                        style = MaterialTheme.typography.bodySmall,
                        color = accentColor,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}