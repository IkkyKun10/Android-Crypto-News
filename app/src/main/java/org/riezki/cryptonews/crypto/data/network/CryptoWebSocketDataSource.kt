package org.riezki.cryptonews.crypto.data.network

import android.util.Log
import io.ktor.client.HttpClient
import io.ktor.client.plugins.websocket.webSocket
import io.ktor.client.request.header
import io.ktor.http.HttpHeaders
import io.ktor.http.URLProtocol
import io.ktor.websocket.Frame
import io.ktor.websocket.readText
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.doubleOrNull
import kotlinx.serialization.json.jsonPrimitive
import kotlinx.serialization.json.longOrNull
import org.riezki.cryptonews.core.data.HttpClientFactory
import org.riezki.cryptonews.core.data.Secrets
import org.riezki.cryptonews.crypto.domain.model.LiveCoinEvent
import javax.inject.Inject
import javax.inject.Singleton


/**
 * @author riezky maisyar
 */

@Singleton
class CryptoWebSocketDataSource @Inject constructor(
    private val httpClient: HttpClient
) {
    private val json = HttpClientFactory.jsonOption

    fun connectAndListen(
        action: String,
        subs: List<String>
    ): Flow<LiveCoinEvent> = flow {
        httpClient.webSocket(
            host = "streamer.cryptocompare.com",
            path = "/v2",
            request = {
                url { protocol = URLProtocol.WSS }
                header(HttpHeaders.Authorization, "Apikey ${Secrets.CRYPTO_KEY}")
            }
        ) {
            val payload = json.encodeToString(WsMessage(action = action, subs = subs))
            send(Frame.Text(payload))

            for (frame in incoming) {
                if (frame is Frame.Text) {
                    val text = frame.readText()
                    Log.i("CryptoWebSocketDataSource", "text => $text")
//                    {"TYPE":"20","MESSAGE":"STREAMERWELCOME","SERVER_UPTIME_SECONDS":2145508,"SERVER_NAME":"07","SERVER_TIME_MS":1757059560577,"CLIENT_ID":2609893,"DATA_FORMAT":"JSON","SOCKET_ID":"4dz/FTHZHGGh779cV83a","SOCKETS_ACTIVE":1,"SOCKETS_REMAINING":0,"RATELIMIT_MAX_SECOND":30,"RATELIMIT_MAX_MINUTE":60,"RATELIMIT_MAX_HOUR":1200,"RATELIMIT_MAX_DAY":10000,"RATELIMIT_MAX_MONTH":20000,"RATELIMIT_REMAINING_SECOND":29,"RATELIMIT_REMAINING_MINUTE":59,"RATELIMIT_REMAINING_HOUR":1198,"RATELIMIT_REMAINING_DAY":9993,"RATELIMIT_REMAINING_MONTH":19989}
//                    {"TYPE":"0","M":"Coinbase","FSYM":"BTC","TSYM":"USD","F":"2","ID":"870729691","TS":1757059551,"TSNS":768000000,"RTS":1757059551,"RTSNS":818000000,"Q":0.00000207,"P":112949.91,"TOTAL":0.2338063137,"CCSEQ":870713246}

                    // Some messages might be arrays or concatenated; try parse as object
                    runCatching {
                        val obj = json.parseToJsonElement(text)
                        Log.i("CryptoWebSocketDataSource", "obj => $obj")
//                        {"TYPE":"20","MESSAGE":"STREAMERWELCOME","SERVER_UPTIME_SECONDS":2145508,"SERVER_NAME":"07","SERVER_TIME_MS":1757059560577,"CLIENT_ID":2609893,"DATA_FORMAT":"JSON","SOCKET_ID":"4dz/FTHZHGGh779cV83a","SOCKETS_ACTIVE":1,"SOCKETS_REMAINING":0,"RATELIMIT_MAX_SECOND":30,"RATELIMIT_MAX_MINUTE":60,"RATELIMIT_MAX_HOUR":1200,"RATELIMIT_MAX_DAY":10000,"RATELIMIT_MAX_MONTH":20000,"RATELIMIT_REMAINING_SECOND":29,"RATELIMIT_REMAINING_MINUTE":59,"RATELIMIT_REMAINING_HOUR":1198,"RATELIMIT_REMAINING_DAY":9993,"RATELIMIT_REMAINING_MONTH":19989}
//                        {"TYPE":"0","M":"Coinbase","FSYM":"BTC","TSYM":"USD","F":"2","ID":"870729691","TS":1757059551,"TSNS":768000000,"RTS":1757059551,"RTSNS":818000000,"Q":0.00000207,"P":112949.91,"TOTAL":0.2338063137,"CCSEQ":870713246}

                        when (obj) {
                            is JsonObject -> parseAndEmit(obj)?.let { emit(it) }
                            else -> {}
                        }
                    }
                }
            }
        }
    }

    suspend fun subscribe(subs: List<String>) {
        sendWsMessage(WsMessage(action = "SubAdd", subs = subs))
    }

    suspend fun unsubscribe(subs: List<String>) {
        sendWsMessage(WsMessage(action = "SubRemove", subs = subs))
    }

    private fun parseAndEmit(jsonObject: JsonObject): LiveCoinEvent? {
        val type = jsonObject["TYPE"]?.jsonPrimitive?.contentOrNull
        return when (type) {
            "20" -> LiveCoinEvent.WelcomeEvent(
                serverUptimeSeconds = jsonObject["SERVER_UPTIME_SECONDS"]?.jsonPrimitive?.longOrNull,
                serverName = jsonObject["SERVER_NAME"]?.jsonPrimitive?.contentOrNull,
                serverTimeMs = jsonObject["SERVER_TIME_MS"]?.jsonPrimitive?.longOrNull,
                clientId = jsonObject["CLIENT_ID"]?.jsonPrimitive?.contentOrNull,
                dataFormat = jsonObject["DATA_FORMAT"]?.jsonPrimitive?.contentOrNull,
                socketId = jsonObject["SOCKET_ID"]?.jsonPrimitive?.contentOrNull,
                socketsActive = jsonObject["SOCKETS_ACTIVE"]?.jsonPrimitive?.contentOrNull?.toIntOrNull(),
                socketsRemaining = jsonObject["SOCKETS_REMAINING"]?.jsonPrimitive?.contentOrNull?.toIntOrNull(),
                rateLimitMaxSecond = jsonObject["RATELIMIT_MAX_SECOND"]?.jsonPrimitive?.contentOrNull?.toIntOrNull(),
                rateLimitMaxMinute = jsonObject["RATELIMIT_MAX_MINUTE"]?.jsonPrimitive?.contentOrNull?.toIntOrNull(),
                rateLimitMaxHour = jsonObject["RATELIMIT_MAX_HOUR"]?.jsonPrimitive?.contentOrNull?.toIntOrNull(),
                rateLimitMaxDay = jsonObject["RATELIMIT_MAX_DAY"]?.jsonPrimitive?.contentOrNull?.toIntOrNull(),
                rateLimitMaxMonth = jsonObject["RATELIMIT_MAX_MONTH"]?.jsonPrimitive?.contentOrNull?.toIntOrNull(),
                rateLimitRemainingSecond = jsonObject["RATELIMIT_REMAINING_SECOND"]?.jsonPrimitive?.contentOrNull?.toIntOrNull(),
                rateLimitRemainingMinute = jsonObject["RATELIMIT_REMAINING_MINUTE"]?.jsonPrimitive?.contentOrNull?.toIntOrNull(),
                rateLimitRemainingHour = jsonObject["RATELIMIT_REMAINING_HOUR"]?.jsonPrimitive?.contentOrNull?.toIntOrNull(),
                rateLimitRemainingDay = jsonObject["RATELIMIT_REMAINING_DAY"]?.jsonPrimitive?.contentOrNull?.toIntOrNull(),
                rateLimitRemainingMonth = jsonObject["RATELIMIT_REMAINING_MONTH"]?.jsonPrimitive?.contentOrNull?.toIntOrNull(),
            )
            "0" -> LiveCoinEvent.TradeTick(
                market = jsonObject["M"]?.jsonPrimitive?.contentOrNull,
                fromSymbol = jsonObject["FSYM"]?.jsonPrimitive?.contentOrNull,
                toSymbol = jsonObject["TSYM"]?.jsonPrimitive?.contentOrNull,
                flags = jsonObject["F"]?.jsonPrimitive?.contentOrNull,
                id = jsonObject["ID"]?.jsonPrimitive?.contentOrNull,
                ts = jsonObject["TS"]?.jsonPrimitive?.longOrNull,
                quantity = jsonObject["Q"]?.jsonPrimitive?.doubleOrNull,
                price = jsonObject["P"]?.jsonPrimitive?.doubleOrNull,
                total = jsonObject["TOTAL"]?.jsonPrimitive?.doubleOrNull,
                rts = jsonObject["RTS"]?.jsonPrimitive?.longOrNull,
                ccseq = jsonObject["CCSEQ"]?.jsonPrimitive?.longOrNull,
                tsns = jsonObject["TSNS"]?.jsonPrimitive?.longOrNull,
                rtsns = jsonObject["RTSNS"]?.jsonPrimitive?.longOrNull,
            )
            else -> null
        }
    }

    private suspend fun sendWsMessage(
        message: WsMessage
    ) {
        httpClient.webSocket(
            host = "streamer.cryptocompare.com",
            path = "/v2",
            request = {
                url { protocol = URLProtocol.WSS }
                header(HttpHeaders.Authorization, "Apikey ${Secrets.CRYPTO_KEY}")
            }
        ) {
            val payload = HttpClientFactory.jsonOption.encodeToString(message)
            send(Frame.Text(payload))
        }
    }

    @Serializable
    private data class WsMessage(
        val action: String,
        val subs: List<String>
    )
}