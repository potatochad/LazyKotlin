# LazyKotlin

A reusable Kotlin Android utility library.

## Initialization (REQUIRED)

**LazyKotlin MUST be initialized before using any utilities that depend on the global application context.**

Without initialization, accessing `LazyKotlin.App` will throw an `UninitializedPropertyAccessException`, and the affected code will fail.

### 1. Initialize in your Application class

Open your Android application's `Application` class and add `LazyKotlin.Init(this)` inside `onCreate()`.

```kotlin
class MyApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        LazyKotlin.Init(this)// needs Application context
    }
}
```

## How it works

`LazyKotlin.Init(context)` stores `applicationContext`, rather than the Activity context and creating a weak reference to activity context and using it when needed.
