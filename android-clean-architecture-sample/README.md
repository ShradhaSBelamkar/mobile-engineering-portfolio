# Android Clean Architecture Sample


![UI look](docs/ui-look.png)

A compact, original sample showing how I structure an Android feature with
Clean Architecture, MVVM, Jetpack Compose, Coroutines/Flow, Dagger, Room and Retrofit.

> Portfolio sample only — not production or client code.

## Architecture

```mermaid
flowchart LR
    UI[Compose UI] --> VM[ViewModel]
    VM --> UC[Use Cases]
    UC --> Repo[Repository Interface]
    Repo --> Impl[Repository Impl]
    Impl --> API[Retrofit API]
    Impl --> DB[(Room Cache)]
    DB -->|Flow| Impl
```

## Design choices

- **Domain layer** has no Android dependencies and is unit-testable.
- **Room is the single source of truth**; network responses update the cache.
- **StateFlow** exposes immutable UI state; one-off events use a separate flow.
- **Dagger** wires dependencies at the app boundary, not inside business logic.
- Errors are modelled explicitly instead of leaking exceptions into the UI.

## Structure

```text
app/src/main/java/com/example/portfolio/
  data/        Retrofit, Room, repository implementation
  domain/      Models, repository contract, use cases
  ui/          Compose screen and ViewModel
  di/          Dagger component and modules
app/src/test/  ViewModel and use-case tests
```
