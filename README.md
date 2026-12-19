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


PERMISSIONS (Permission)

Requires `LazyKotlin.Init(app)` and `LazyKotlin.InitActivity(activity)` for permission requests.

- `Permission.notification()` — Requests notification permission.
- `Permission.camera()` — Requests camera permission.
- `Permission.locationFine()` / `locationCoarse()` — Requests location permission.
- `Permission.readStorage()` / `writeStorage()` — Requests storage permission.
- `Permission.recordAudio()` — Requests microphone permission.
- `Permission.readContacts()` — Requests contacts permission.
- `Permission.sendSMS()` / `callPhone()` — Requests SMS or phone permission.
- `Permission.readPhoneState()` — Requests phone state permission.
- `Permission.backgroundLocation()` — Requests background location permission.
- `Permission.bodySensors()` — Requests body sensor permission.
- `Permission.writeSecureSettings()` — Checks secure settings permission.
- `Permission.appearOnTop()` — Opens overlay permission settings.
- `Permission.ignoreOptimizations()` — Opens battery optimization settings.
- `Permission.installApk()` — Opens unknown app installation settings.
- `Permission.deviceAdmin(receiverClass)` — Requests device administrator activation.

Permission request functions accept an optional `onGranted: Do` callback and return `Bool`. Returns `true` if already granted, otherwise launches the request and returns `false`.

Permission checks:
- `Permission.hasOverlay(pkg)`
- `Permission.hasUsage(pkg)`
- `Permission.hasNotification(pkg)`
- `Permission.hasCamera(pkg)`
- `Permission.hasMic(pkg)`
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
- `isBatteryOptimizationDisabled()` — Checks whether battery optimization is ignored.
- `isUsageP_Enabled()` — Checks usage statistics access.
- `isNotificationEnabled()` — Checks whether the app is an enabled notification listener.
- `Android8OrAbove(Do)` — Executes a callback on Android 8+.

---

SCROLL

Compose scroll utilities. Requires Compose.

Types:
- `Scroll` — Alias for `ScrollState`.
- `LazyList` — Alias for `LazyListState`.

Creation (Composable):
- `Scroll()` / `r_Scroll()` — Creates a remembered ScrollState.
- `LazyList()` — Creates a remembered LazyListState.

Modifiers:
- `Mod.scroll(v, h, r_v, r_h)` — Enables vertical and/or horizontal scrolling.
- `Mod.Yscroll(r_v, scroll)` — Vertical scrolling.
- `Mod.Xscroll(r_h, scroll)` — Horizontal scrolling.

Properties:
- `Scroll.it` — Current scroll position; setting it scrolls to the value.
- `Scroll.size` — Maximum scroll position.
- `Scroll.isMax` — Whether scrolling has reached the maximum.
- `LazyList.it` — Approximate scroll position in pixels.
- `LazyList.size` — Estimated total content height.

Actions:
- `Scroll.toBottom()` / `LazyList.toBottom()` — Scrolls to the bottom.
- `Scroll.scroll(value)` / `LazyList.scroll(value)` — Animates by a pixel distance.
- `Scroll.goTo(value)` — Scrolls to a position.
- `LazyList.goTo(value)` — Scrolls by pixel position.
- `LazyList.goToLine(index)` — Scrolls to an item index.
- `LazyList.goToLineCentered(index)` — Positions an item approximately in the centre.

Scroll actions use `wait` internally. Suspend functions should be called from a coroutine where required.




**INPUT (Input.kt)**

Requires Compose.

Keyboard:

- `Keyboard.track()` — Composable. Tracks keyboard height (`h`) and visibility (`isOpen`).
- `View.showKeyboard()` — Opens keyboard for a View.
- `AppFocus.clear()` — Requests focus clearing.
- `AppFocus.track()` — Composable. Tracks and executes focus clearing.
- `Mod.canFocus()` — Adds a FocusRequester.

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
