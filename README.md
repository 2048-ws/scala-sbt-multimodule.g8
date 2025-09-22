# scala-sbt-multimodule.g8

Giter8 template for a Scala 3 multi-module project (pure FP leaning):

- Modules: `core` (pure logic) and `app` (IOApp)
- Centralized dependency versions in `project/Deps.scala`
- Testing: MUnit, ScalaCheck, munit-scalacheck, discipline-munit
- Cats pre-wired: `cats-core` (both), `cats-effect` (app), `cats-laws` (core/test)
- Scalafmt configured and enabled on compile

## Usage

```bash
sbt new 2048-ws/scala-sbt-multimodule.g8 \
  --name=my-app \
  --org=com.example \
  --package=com.example.app \
  --policy_sha=main
```

Notes:

- Use `@tag-or-branch` if you need a specific revision.
- You can override version placeholders during generation, for example: `scala_version=3.7.0`.

## What You Get

- `build.sbt` with `root` aggregator and `core`, `app` subprojects
- `project/Deps.scala` centralizing versions with typed `ModuleID`s
- `core` module for pure domain logic with discipline test stack
- `app` module with `IOApp.Simple` entrypoint


## Quick Start

```bash
sbt -v test
```

Useful commands:

```bash
sbt scalafmtAll            # format sources
sbt scalafmtSbt            # format sbt files
sbt scalafmtCheckAll       # check formatting
```
