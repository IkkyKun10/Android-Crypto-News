package org.riezki.cryptonews.crypto.domain.model

sealed class LiveCoinEvent {

    data class WelcomeEvent(
        val serverUptimeSeconds: Long?,
        val serverName: String?,
        val serverTimeMs: Long?,
        val clientId: String?,
        val dataFormat: String?,
        val socketId: String?,
        val socketsActive: Int?,
        val socketsRemaining: Int?,
        val rateLimitMaxSecond: Int?,
        val rateLimitMaxMinute: Int?,
        val rateLimitMaxHour: Int?,
        val rateLimitMaxDay: Int?,
        val rateLimitMaxMonth: Int?,
        val rateLimitRemainingSecond: Int?,
        val rateLimitRemainingMinute: Int?,
        val rateLimitRemainingHour: Int?,
        val rateLimitRemainingDay: Int?,
        val rateLimitRemainingMonth: Int?
    ) : LiveCoinEvent()

    data class TradeTick(
        val market: String?, // M
        val fromSymbol: String?, // FSYM
        val toSymbol: String?, // TSYM
        val flags: String?, // F
        val id: String?, // ID
        val ts: Long?, // TS
        val quantity: Double?, // Q
        val price: Double?, // P
        val total: Double?, // TOTAL
        val rts: Long?, // RTS
        val ccseq: Long?, // CCSEQ
        val tsns: Long?, // TSNS
        val rtsns: Long? // RTSNS
    ) : LiveCoinEvent()
}