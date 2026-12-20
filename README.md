> A dependency held together by questionable naming, custom helpers and pure stubbornness.
>
> — LazyKotlin

<sub>*A reusable Kotlin Android utility library, currently under development.</sub>




**INITIALIZATION (MANDATORY, red)**
1. `LazyKotlin.Init(app)` — Call once in the Application class `onCreate()`.
2. `LazyKotlin.InitActivity(activity)` — Call in each Activity's `onCreate()`.
3. `LazyKotlin.InitOnSetContent()` — Call inside the root Compose `setContent`.

Never assume global variables, scopes, navigation or activity references are initialized before their respective initialization functions.


**STORAGE**
- Do not use LazyKotlin's data-saving functionality for now; it is currently not working.
