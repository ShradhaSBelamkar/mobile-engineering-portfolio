package com.shradha.aiagent.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shradha.aiagent.agent.AgentEngine
import com.shradha.aiagent.agent.AgentResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class AgentUiState(
    val goal: String = "",
    val isRunning: Boolean = false,
    val result: AgentResult? = null,
    val error: String? = null,
)

class AgentViewModel(
    private val engine: AgentEngine,
) : ViewModel() {

    private val _state = MutableStateFlow(AgentUiState())
    val state: StateFlow<AgentUiState> = _state.asStateFlow()

    fun onGoalChanged(value: String) {
        _state.value = _state.value.copy(goal = value, error = null)
    }

    fun runAgent() {
        val goal = _state.value.goal
        viewModelScope.launch {
            _state.value = _state.value.copy(isRunning = true, error = null)
            runCatching { engine.run(goal) }
                .onSuccess { result ->
                    _state.value = _state.value.copy(isRunning = false, result = result)
                }
                .onFailure { error ->
                    _state.value = _state.value.copy(
                        isRunning = false,
                        error = error.message ?: "Something went wrong",
                    )
                }
        }
    }
}
