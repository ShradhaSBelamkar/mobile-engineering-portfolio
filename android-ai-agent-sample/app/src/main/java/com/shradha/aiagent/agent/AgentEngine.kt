package com.shradha.aiagent.agent

import com.shradha.aiagent.tools.AgentTool

data class AgentResult(
    val answer: String,
    val steps: List<String>,
)

/**
 * Tiny planning loop for the sample.
 *
 * A real agent would ask a model to choose the next tool. Here the choice is
 * rule-based so the sample runs offline and the behaviour is easy to test.
 */
class AgentEngine(
    private val tools: List<AgentTool>,
) {
    suspend fun run(goal: String): AgentResult {
        val cleanGoal = goal.trim()
        require(cleanGoal.isNotEmpty()) { "Goal must not be blank" }

        val tool = tools.firstOrNull { it.canHandle(cleanGoal) }
            ?: return AgentResult(
                answer = "I do not have a tool for that yet. Try a reminder, a summary, or a calculation.",
                steps = listOf("Read goal", "No matching tool found"),
            )

        val output = tool.execute(cleanGoal)
        return AgentResult(
            answer = output,
            steps = listOf(
                "Read goal",
                "Selected tool: ${tool.name}",
                "Ran tool and prepared the answer",
            ),
        )
    }
}
