package com.shradha.aiagent

import com.shradha.aiagent.agent.AgentEngine
import com.shradha.aiagent.tools.defaultTools
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AgentEngineTest {

    private val engine = AgentEngine(defaultTools())

    @Test
    fun `calculator goal uses calculator tool`() = runTest {
        val result = engine.run("Calculate 40 - 27")

        assertEquals("40 - 27 = 13", result.answer)
        assertTrue(result.steps.any { it.contains("calculator") })
    }

    @Test
    fun `reminder goal keeps the task text`() = runTest {
        val result = engine.run("Remind me to review the release notes")

        assertEquals("Reminder noted: review the release notes", result.answer)
    }

    @Test
    fun `unknown goal explains the limit`() = runTest {
        val result = engine.run("Book a flight to Pune")

        assertTrue(result.answer.contains("do not have a tool"))
    }
}
