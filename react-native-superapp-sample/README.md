# React Native SuperApp Sample


![UI look](docs/ui-look.png)

A compact, original TypeScript sample showing modular SuperApp-style feature
boundaries, React Navigation, Redux Toolkit state, a typed native bridge and Jest tests.

> Portfolio sample only — not production or client code.

## Architecture

```mermaid
flowchart TD
    App[App Shell] --> Nav[React Navigation]
    Nav --> Home[Home Feature]
    Nav --> Chat[Chat Feature]
    Nav --> Profile[Profile Feature]
    Home --> Store[Redux Store]
    Chat --> Store
    Store --> Bridge[Typed Native Bridge]
    Bridge --> Native[Android Kotlin Module]
```

## Design choices

- Features own their screens and local state; the shell owns navigation.
- Redux Toolkit slices stay small; screens read state with typed selectors to limit re-renders.
- Native capabilities are exposed through a typed TypeScript facade, never
  accessed directly from screens.
- Deep links and analytics events are centralised in the app shell.
