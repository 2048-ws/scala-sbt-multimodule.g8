# AGENTS.md — Root

> Language Policy (pinned): `./docs/policy/lang/scala.md` @ $policy_sha$

## Global Rules
- Prefer purely functional style (no `var`, no `null`, avoid side effects in pure code).
- Favor total, referentially transparent functions; provide explicit result types.
- Tests: MUnit by default; reserve `@slow` for long-running.

## Modules
- `core`: domain types, pure logic, type classes; law testing with discipline.
- `app`: orchestration and effects using cats-effect `IOApp`.

