# Android AI Agent Sample


![UI look](docs/ui-look.png)

A small Kotlin sample showing how a mobile AI agent can plan a task, pick a tool,
run it, and explain the result — without hiding the steps from the user.

This is a portfolio sample written for learning and discussion. It is not
production code and it does not call a paid AI service by default.

## What it does

Type a goal such as:

- `Remind me to review the release notes`
- `Summarise: Compose state should be hoisted to the screen level`
- `Calculate 40 - 27`

The agent:

1. Reads the goal.
2. Chooses one simple tool: reminder, summariser, or calculator.
3. Runs the tool.
4. Returns the answer with a short trace of the steps it took.

The trace matters. In a real product, people should be able to see why the
agent did something, especially before it sends a message, changes data, or
spends money.

## Design notes

- `AgentEngine` keeps the planning logic separate from Android UI code.
- `AgentTool` is a small interface, so new tools can be added without changing
  the engine.
- `FakeLlmClient` keeps the sample runnable offline. Swap it for a real model
  client behind the same interface when you are ready.
- Unit tests cover tool selection and the calculator path.

## Run the tests

```bash
./gradlew test
```

## Ideas to extend it

- Add a calendar tool with a confirmation step before creating an event.
- Stream partial answers to the UI with `Flow`.
- Store conversation history in Room.
- Add guardrails: tool allow-list, max steps, and user approval for writes.
