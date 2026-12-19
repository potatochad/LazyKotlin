> A dependency held together by questionable naming, custom helpers and pure stubbornness.
>
> — LazyKotlin

<sub>*A reusable Kotlin Android utility library, currently under development.</sub>



<details>
<summary>Instructions for an AI</summary>

INITIALIZATION (MANDATORY)

Most LazyKotlin functionality depends on initialization. Always initialize before using the library.

1. `LazyKotlin.Init(app)` — Call once in the Application class `onCreate()`. Initializes global context, package name, coroutine scopes, worker, crash logging and activity lifecycle tracking.

2. `LazyKotlin.InitActivity(activity)` — Call in each Activity's `onCreate()`. Initializes activity reference and permission launcher.

3. `LazyKotlin.InitOnSetContent()` — Call inside the root Compose `setContent`. Initializes screen dimensions, density, Compose scope, navigation controller and UI callbacks.

Do not assume global variables, scopes, navigation or activity references are initialized before their respective initialization functions.




# LazyKotlin AI Instructions

## Source Navigation

- `library/src/main/java/com/lazy/kotlin/Globals.kt` — Mandatory initialization and global variables. Understand initialization requirements before using the library.
- `library/src/main/java/com/lazy/kotlin/utils/` — General utilities, logic, helpers and extensions.
- `library/src/main/java/com/lazy/kotlin/ui/` — UI-related functionality, primarily Compose components and UI helpers.

## Rules

- Always inspect relevant source files before using an API.
- Never assume function names, parameters or behaviour.
- Follow existing LazyKotlin conventions.
- Check initialization requirements before using global functionality.
- Prefer existing library functionality over reinventing it.
- Treat source code as the authoritative API reference.
