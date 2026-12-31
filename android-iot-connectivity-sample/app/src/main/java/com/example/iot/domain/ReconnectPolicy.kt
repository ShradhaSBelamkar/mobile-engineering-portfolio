package com.example.iot.domain

import kotlin.math.min
import kotlin.random.Random

/** Exponential backoff with jitter; pure and unit-testable. */
class ReconnectPolicy(
    private val baseMs: Long = 1_000,
    private val capMs: Long = 30_000,
    private val maxAttempts: Int = 6,
    private val random: Random = Random.Default,
) {
    fun shouldRetry(attempt: Int): Boolean = attempt in 1..maxAttempts

    fun delayFor(attempt: Int): Long {
        val exp = baseMs shl (attempt - 1).coerceIn(0, 10)
        val capped = min(exp, capMs)
        val jitter = random.nextLong(0, capped / 4 + 1)
        return capped + jitter
    }
}
