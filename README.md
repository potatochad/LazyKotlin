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



SERVICE UTILITIES

Requires `LazyKotlin.Init(app)` before use.

- `LazyIntent(service)` — Creates an Intent using the global application context and a Service KClass.
- `LazyIntent(ctx, service)` — Creates an Intent using a supplied Context.
- `start(service)` — Starts a Service using KClass or Java Class.
- `startForeground(service)` — Starts a foreground Service, using `startForegroundService()` on Android 8+.
- `stop(service)` — Stops a Service using KClass or Java Class.
- `SystemService(name)` — Gets an Android system service by name.
- `SystemService(type)` — Gets a typed Android system service using KClass.

Service parameters accept either `KClass<out Service>` or `Class<out Service>` where supported.

All global-context functions depend on initialized `App`.
