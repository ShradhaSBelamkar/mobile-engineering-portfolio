package com.example.iot.data

import com.example.iot.domain.ConnectionState
import com.example.iot.domain.DeviceCommand
import com.example.iot.domain.ReconnectPolicy
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

interface BleClient {
    suspend fun scan(): String?          // returns deviceId
    suspend fun connect(deviceId: String): Boolean
    suspend fun discoverServices(deviceId: String): Boolean
    suspend fun send(command: DeviceCommand): Boolean
    fun disconnect()
}

interface WifiProvisioner {
    suspend fun provision(ssid: String): Boolean
}

/**
 * Orchestrates BLE-first connection with Wi-Fi provisioning fallback.
 * Hardware is behind interfaces so the state machine is fully testable.
 */
class ConnectivityRepository(
    private val ble: BleClient,
    private val wifi: WifiProvisioner,
    private val reconnect: ReconnectPolicy = ReconnectPolicy(),
) {
    private val _state = MutableStateFlow<ConnectionState>(ConnectionState.Disconnected)
    val state: StateFlow<ConnectionState> = _state.asStateFlow()

    private val pending = ArrayDeque<DeviceCommand>()

    suspend fun connect(preferredSsid: String? = null) {
        _state.value = ConnectionState.Scanning
        val deviceId = ble.scan()
        if (deviceId == null) {
            // Fall back to Wi-Fi provisioning when BLE discovery finds nothing.
            if (preferredSsid != null && wifi.provision(preferredSsid)) {
                _state.value = ConnectionState.Ready("wifi:$preferredSsid")
            } else {
                _state.value = ConnectionState.Failed("Device not found. Check Bluetooth and try again.")
            }
            return
        }
        attemptConnect(deviceId, attempt = 1)
    }

    private suspend fun attemptConnect(deviceId: String, attempt: Int) {
        _state.value = ConnectionState.Connecting(deviceId)
        if (ble.connect(deviceId)) {
            _state.value = ConnectionState.Discovering(deviceId)
            if (ble.discoverServices(deviceId)) {
                _state.value = ConnectionState.Ready(deviceId)
                flushQueue()
                return
            }
        }
        if (reconnect.shouldRetry(attempt)) {
            val wait = reconnect.delayFor(attempt)
            _state.value = ConnectionState.Reconnecting(deviceId, attempt, wait)
            delay(wait)
            attemptConnect(deviceId, attempt + 1)
        } else {
            _state.value = ConnectionState.Failed("Could not connect after $attempt attempts.")
        }
    }

    suspend fun enqueue(command: DeviceCommand) {
        if (_state.value is ConnectionState.Ready && ble.send(command)) return
        if (pending.none { it.idempotencyKey == command.idempotencyKey }) pending.addLast(command)
    }

    private suspend fun flushQueue() {
        while (pending.isNotEmpty()) {
            val next = pending.first()
            if (!ble.send(next)) return // keep order; retry on next Ready
            pending.removeFirst()
        }
    }

    fun disconnect() {
        ble.disconnect()
        _state.value = ConnectionState.Disconnected
    }
}
