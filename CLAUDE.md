# CLAUDE.md

Internal instructions for Claude Code. Not user-facing documentation.

## Reference Documents

| Document | Purpose |
|----------|---------|
| [`README.md`](README.md) | Setup, build commands, API reference, schema migrations |
| [`docs/PROJECT_DESCRIPTION.md`](docs/PROJECT_DESCRIPTION.md) | Domain model, features, scope |
| [`docs/HIGH_LEVEL_FLOW.md`](docs/HIGH_LEVEL_FLOW.md) | Architecture, request flow, design decisions |
| [`docs/CODING_STANDARDS.md`](docs/CODING_STANDARDS.md) | Java standards, layering rules, naming, testing |

When a user asks about project details, setup, or features, refer them to `README.md`.
If `README.md` is missing information, update it first, then answer from the updated file.

## Instructions for Claude Code

1. Strictly follow the standards in [`docs/CODING_STANDARDS.md`](docs/CODING_STANDARDS.md).
2. Always update `README.md` when significant changes, new features, or setup instructions change.
3. Never make a codebase change without considering whether `README.md` needs a corresponding update.
4. After every correction or feedback from the user, add a rule to this file so the mistake is not repeated.
5. ALWAYS ensure the Single Responsibility Principle (SRP) is followed; business logic must be in the domain layer, never in controllers or repositories.
6. NEVER hardcode secrets; use environment variables. Always use parameterized queries for database access to prevent SQL injection.

## Self-Improvement Loop

- After every correction or piece of feedback from the user, add a rule to this `CLAUDE.md` file so the mistake is not repeated.
