package com.example.iot

import com.example.iot.domain.ReconnectPolicy
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class ReconnectPolicyTest {
    private val policy = ReconnectPolicy(random = Random(42))

    @Test fun `retries are bounded`() {
        assertTrue(policy.shouldRetry(1))
        assertTrue(policy.shouldRetry(6))
        assertFalse(policy.shouldRetry(7))
    }

    @Test fun `delay grows and is capped with jitter`() {
        val first = policy.delayFor(1)
        val later = policy.delayFor(6)
        assertTrue(first in 1_000..1_250)
        assertTrue(later in 30_000..37_500)
    }

    @Test fun `attempt numbering starts at one`() {
        assertEquals(false, policy.shouldRetry(0))
    }
}
