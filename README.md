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



- `Permission.hasLocation(pkg)`
- `Permission.hasContacts(pkg)`
- `Permission.hasStorage(pkg)`
- `Permission.hasPhone(pkg)`
- `Permission.hasSms(pkg)`
- `Permission.hasCalendar(pkg)`
- `Permission.hasBluetooth(pkg)`
- `Permission.hasAccessibility(pkg)`

OTHER UTILITIES

- `GotInternet()` — Checks internet connectivity.
- `isBatteryOptimizationDisabled()` — Checks whether batter- `Mod.canFocus()` — Adds a FocusRequester.

InputField:

- `InputField(initialText, UIStrOn = yes)` — Creates a text input state.
- `it` — TextFieldValue state.
- `text` — Current text as Str.
- `selection` — Current TextRange.
- `it(value)` — Replaces TextFieldValue.
- `text(str)` — Changes text.
- `text(str, select)` — Changes text and selection.
- `cursor(pos)` — Moves cursor.
- `select(pos1, pos2)` — Selects text range.
- `bold()`, `gold()`, `green()`, `red()`, `white()`, `black()`, `darkGray()`, `gray()` — Apply text styling.
- `size(x)` — Sets text size using Int, Float or TextUnit.
- `FixedInputScroll(text, done, scroll)` — Automatically adjusts scroll position to follow the cursor.

**TYPE CHECKING (IsX.kt)**

Reflection utilities. Most functions accept `Class<*>` and return Bool.

- Type checks: `isString`, `isInteger`, `isBoolean`, `isLong`, `isDouble`, `isFloat`, `isShort`, `isByte`, `isCharacter`, `isVoid`, `isNumber`, `isPrimitive`, `isArray`, `isEnum`.
- Class properties: `isInterface`, `isAnnotation`, `isSynthetic`, `isAnonymous`, `isLocal`, `isMember`, `isNested`, `isAbstract`, `isFinal`.
- Visibility/modifiers: `isPublic`, `isPrivate`, `isProtected`, `isStatic`, `isStrict`, `isSynchronized`, `isNative`, `isTransient`, `isVolatile`.
- Collections: `isCollection`, `isList`, `isMutableList`, `isSet`, `isMutableSet`, `isMap`, `isMutableMap`, `isIterable`, `isIterator`, `isSequence`.
- Other types: `isComparable`, `isCloneable`, `isSerializable`, `isThrowable`, `isException`, `isRuntimeException`, `isError`, `isThread`, `isObject`.
- Package checks: `isComplexClass`, `isJavaClass`, `isKotlinClass`, `isAndroidClass`, `isMyAppClass`.
- Structure checks: `isInnerClass`, `hasSuperclass`, `hasInterfaces`, `hasAnnotations`, `hasMethods`, `hasFields`, `hasConstructors`.
- `Any.isArray` — Property checking whether an object is an array.

`isComplexClass` and `isMyAppClass` depend on initialized `pkgMyApp`.

**MODIFIER UTILITIES (Mod.kt)**

`Mod` is a typealias for Compose `Modifier`.

- `space(s)` — Padding on all sides.
- `space(x, y)` — Horizontal and vertical padding.
- `space(start, top, end, bottom)` — Individual padding.
- `w(min, max)` — Width constraints.
- `h(min, max)` — Height constraints.
- `s(value)` — Sets size.
- `s(callback)` — Reports measured IntSize.
- `center()` — Centers content.
- `round(x)` — Applies rounded clipping.
- `maxS()`, `maxW()`, `maxH()` — Fill available size, width or height.
- `click(animate = yes, Do)` — Click listener with optional indication.
- `clickOrHold(hold = yes, action)` — Long-press listener when enabled; otherwise click listener.
- `mix(new)` — Combines modifiers.
- Backgrounds: `transparent()`, `black()`, `white()`, `red()`, `green()`, `blue()`, `cardColor()`.
- `getW(callback)` / `getH(callback)` — Reports measured width or height.
- `hasTag<T>()` — Checks for a modifier alignment tag.

Alignment tags:

- `centerX`, `centerY`, `center`
- `top`, `bottom`, `start`, `end`

Automatic alignment helpers:

- `AutoHorizontalArrangement(mod)`
- `AutoVerticalAlignment(mod)`
- `AutoHorizontalAlignment(mod)`
- `AutoVerticalArrangement(mod)`

**NOTIFICATIONS (Notification.kt)**

Requires `LazyKotlin.Init(app)`.

Rules:

- Never store notification values in global variables.
- Use one consistent notification channel ID.
- Call `NotificationChannel()` during app startup to create the channel.

Functions:

- `NotificationBuilder()` — Creates a NotificationCompat.Builder using global App context, channel ID and app icon.
- `NotificationManager()` — Gets Android NotificationManager.
- `NotificationChannel()` — Creates the notification channel on Android 8+.

Builder extensions (return builder):

- `silentUpdates(x = yes)` — Enables/disables alerting only once.
- `title(x)` — Sets notification title.
- `text(x)` — Sets notification text.
- `image(bitmap)` — Sets large icon.
- `icon(resId)` — Sets small icon.

RemoteViews extensions:

- `text(id, value)` — Sets text.
- `image(id, resId)` — Sets image resource.
- `visible(id, visible)` — Sets visibility.
- `click(id, pendingIntent)` — Sets click action.
- `color(id, color)` — Sets text color.
