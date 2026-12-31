package com.example.iot.domain

sealed interface ConnectionState {
    data object Disconnected : ConnectionState
    data object Scanning : ConnectionState
    data class Connecting(val deviceId: String) : ConnectionState
    data class Discovering(val deviceId: String) : ConnectionState
    data class Ready(val deviceId: String) : ConnectionState
    data class Reconnecting(val deviceId: String, val attempt: Int, val delayMs: Long) : ConnectionState
    data class Failed(val reason: String, val recoverable: Boolean = true) : ConnectionState
}

data class DeviceCommand(
    val idempotencyKey: String,
    val type: String,
    val payload: Map<String, String> = emptyMap(),
    val timeoutMs: Long = 10_000,
)
