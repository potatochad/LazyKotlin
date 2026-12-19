> A dependency held together by questionable naming, custom helpers and pure stubbornness.
>
> — LazyKotlin

<sub>*A reusable Kotlin Android utility library, currently under development.</sub>





<details>
<summary>Instructions for an AI</summary>

**MANDATORY: Read the [repository guide](https://github.com/potatochad/LazyKotlin/blob/main/FindFilesAI.md) first.**

Use it to locate and inspect relevant source files before using LazyKotlin. Never guess API names, parameters or behaviour.

**UI REQUIREMENTS**
- Prefer LazyKotlin's `/ui` components and utilities for all UI development.
- Inspect existing components before using standard Compose or Material3 alternatives.
- Avoid external UI components when LazyKotlin provides equivalent functionality.

**STORAGE**
- Do not use LazyKotlin's data-saving functionality for now; it is currently not working.
- Use temporary in-memory state instead.

**INITIALIZATION (MANDATORY)**

1. `LazyKotlin.Init(app)` — Call once in the Application class `onCreate()`.
2. `LazyKotlin.InitActivity(activity)` — Call in each Activity's `onCreate()`.
3. `LazyKotlin.InitOnSetContent()` — Call inside the root Compose `setContent`.

Never assume global variables, scopes, navigation or activity references are initialized before their respective initialization functions.

</details>
