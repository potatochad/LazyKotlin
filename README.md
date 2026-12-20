# LazyKotlin

> **WARNING: HEAVILY UNDER DEVELOPMENT**
>
> This dependency is actively changing. APIs, functionality and internal behaviour may change without notice. Do not assume anything is stable.
>
> **Initialization is mandatory.** Missing required initialization calls can cause silent failures, unexpected behaviour or application crashes.
>
> Follow the initialization requirements below before using any LazyKotlin functionality.

## 🔴 INITIALIZATION (MANDATORY)

All three initialization steps are REQUIRED.

1. `LazyKotlin.Init(app)` — Call **once** in the `Application` class `onCreate()`.
2. `LazyKotlin.InitActivity(activity)` — Call in **every Activity's** `onCreate()`.
3. `LazyKotlin.InitOnSetContent()` — Call inside the root `setContent`.

**Do not skip, delay or assume these calls happen automatically.**

Never assume global variables, scopes, navigation or Activity references are initialized before their respective initialization functions have been called.

Using functionality before its required initialization may silently fail or crash your application.

### Quick Usage Example

```kotlin
class TheApp : Application() {
    override fun onCreate() {
        super.onCreate()

        LazyKotlin.Init(this)
    }
}

class AppUI : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        LazyKotlin.InitActivity(this)

        setContent {
            LazyKotlin.InitOnSetContent()

            // Your Compose UI
        }
    }
}
```

## STORAGE

🔴 **Currently not working.**

Do not use LazyKotlin's data-saving functionality for now. It is not reliable and may cause data loss or unexpected behaviour.


## USAGE EXAMPLES

```kotlin
Spacer(modifier = Modifier.height(4.dp))
```
```kotlin
move(4)
```

---

```kotlin
Modifier.maxSize()
```
```kotlin
Mod.maxS()
```

