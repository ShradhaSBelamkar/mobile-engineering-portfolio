package com.shradha.aiagent.tools

interface AgentTool {
    val name: String
    fun canHandle(goal: String): Boolean
    suspend fun execute(goal: String): String
}

class ReminderTool : AgentTool {
    override val name = "reminder"

    override fun canHandle(goal: String): Boolean =
        goal.startsWith("remind me", ignoreCase = true)

    override suspend fun execute(goal: String): String {
        val task = goal.removePrefix("Remind me to").removePrefix("remind me to").trim()
        return if (task.isEmpty()) {
            "What should I remind you about?"
        } else {
            "Reminder noted: $task"
        }
    }
}

class SummariseTool : AgentTool {
    override val name = "summariser"

    override fun canHandle(goal: String): Boolean =
        goal.startsWith("summarise:", ignoreCase = true) ||
            goal.startsWith("summarize:", ignoreCase = true)

    override suspend fun execute(goal: String): String {
        val text = goal.substringAfter(':').trim()
        if (text.isEmpty()) return "Please add the text after 'Summarise:'."
        val firstSentence = text.substringBefore('.').trim()
        return "Summary: $firstSentence."
    }
}

class CalculatorTool : AgentTool {
    override val name = "calculator"

    override fun canHandle(goal: String): Boolean =
        goal.startsWith("calculate", ignoreCase = true)

    override suspend fun execute(goal: String): String {
        val expression = goal.removePrefix("Calculate").removePrefix("calculate").trim()
        val parts = expression.split(" ").filter { it.isNotBlank() }
        if (parts.size != 3) return "Try: Calculate 40 - 27"

        val left = parts[0].toDoubleOrNull() ?: return "I could not read the first number."
        val right = parts[2].toDoubleOrNull() ?: return "I could not read the second number."
        val result = when (parts[1]) {
            "+" -> left + right
            "-" -> left - right
            "*" -> left * right
            "/" -> if (right == 0.0) return "Division by zero is not allowed." else left / right
            else -> return "Supported operators: + - * /"
        }
        val formatted = if (result % 1.0 == 0.0) result.toInt().toString() else result.toString()
        return "$expression = $formatted"
    }
}

fun defaultTools(): List<AgentTool> = listOf(
    ReminderTool(),
    SummariseTool(),
    CalculatorTool(),
)
