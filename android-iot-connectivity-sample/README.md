# Android IoT Connectivity Sample


![UI look](docs/ui-look.png)

Original portfolio sample demonstrating BLE / Wi-Fi / IoT connectivity architecture for Android, informed by connected-device product experience. **Not client, employer or production code**; all device names, UUIDs and payloads are illustrative.

## What it shows
- Kotlin + Coroutines/Flow connection state machine (`Disconnected → Scanning → Connecting → Discovering → Ready → Reconnecting`)
- BLE scanning/GATT abstraction behind a repository interface, so UI and domain stay testable without hardware
- Wi-Fi provisioning fallback flow and exponential-backoff reconnect strategy with jitter
- Offline command queue with idempotency keys, timeouts and user-visible sync state
- Jetpack Compose-ready UI state, Hilt-style dependency boundaries, unit tests for the state machine

## Architecture
```mermaid
flowchart LR
  UI[Compose UI] --> VM[ViewModel]
  VM --> UC[ConnectDevice UseCase]
  UC --> REPO[ConnectivityRepository]
  REPO --> BLE[BLE GATT Client]
  REPO --> WIFI[Wi-Fi Provisioner]
  REPO --> QUEUE[(Offline Command Queue)]
  BLE --> DEV[IoT Device]
  WIFI --> DEV
```

## Reconnect strategy
1. Immediate retry once for transient GATT errors.
2. Exponential backoff 1s → 2s → 4s → 8s → 30s cap, with random jitter.
3. Pause retries when Bluetooth/Wi-Fi is off or app is backgrounded beyond policy.
4. Surface `Reconnecting(attempt, nextRetryAt)` to UI; never silently spin.
5. Give up to a recoverable error state with a clear user action.

## Experience mapping
Connected-IoT Android work (BLE/Wi-Fi), Clean Architecture/MVVM, Kotlin Coroutines/Flow, offline-first design and release-quality error handling.
