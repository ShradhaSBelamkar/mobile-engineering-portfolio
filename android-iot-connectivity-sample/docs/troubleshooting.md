# Connectivity Troubleshooting Checklist

| Symptom | Likely cause | User-facing recovery |
|---|---|---|
| Scan finds nothing | Bluetooth off / permission denied / device asleep | Prompt to enable Bluetooth, re-check permissions, wake device |
| Connects then drops | Weak signal, GATT cache stale, bonding issue | Auto-reconnect with backoff; suggest moving closer; clear bonding as last resort |
| Services missing | Firmware mismatch | Show firmware-update path, block commands safely |
| Wi-Fi provisioning fails | Wrong SSID/password, 5 GHz-only network | Explain 2.4 GHz requirement where applicable, retry form |
| Commands queued forever | Device offline | Show queued count + last-sync time, allow cancel |

Principles: never hide state, every failure has a next action, logs capture state transitions (no payloads/PII).
