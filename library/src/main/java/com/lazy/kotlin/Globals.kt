package com.lazy.kotlin

import com.lazy.kotlin.utils.*
import android.app.*
import android.content.*
import android.os.*
import androidx.compose.ui.unit.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.*
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.ComponentActivity
import androidx.lifecycle.lifecycleScope
import androidx.core.view.*
import kotlinx.coroutines.*
import java.lang.ref.WeakReference


lateinit var App: Context
lateinit var pkgMyApp: Str
lateinit var permission: ActivityResultLauncher<Str>
lateinit var AppNav: NavHostController

var AppH by mState(0.dp)
var AppW by mState(0.dp)
var AppLazyH by mState(0.dp)
var AppDensity by mState(0f)

//compose scope (lives as long as compose: not recommended)
lateinit var scope: CoroutineScope

//app scope (default)
lateinit var appScope: CoroutineScope

lateinit var appNonUIScope: CoroutineScope
lateinit var appWorker: OneWorker


//!!difficult to use ON PURPOSE. Activity should be used only when necessary
//*component activity, same as activity, just more UI features*
object AppActivity {
    private var activityRef: WeakReference<ComponentActivity>? = null

    var it: ComponentActivity?
        get() = activityRef?.get()
        set(value) {
            activityRef = value?.let { WeakReference(it) }
        }
}


object LazyKotlin {
    fun Init(app: Application) {
        App = app.applicationContext
        pkgMyApp = App.packageName

        appWorker = OneWorker()
        appScope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)
        appNonUIScope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

        app.registerActivityLifecycleCallbacks(
            LazyKotlinLifecycle()
        )
    }

    fun InitActivity(activity: ComponentActivity) {
        AppActivity.it = activity
        
        permission = activity.registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { granted ->
        }
    }

    @Composable
    fun InitOnSetContent() {
        AppDensity = Device.density
        AppH = Device.screenH
        AppW = Device.screenW

        scope = rememberCoroutineScope()
        AppNav = rememberNavController()
    }
}


//ACTIVITY LIFECYCLE
internal var AppStarted = no
    private set

internal var AppResumed = no
    private set

internal var AppActivityCount = 0
    private set


object AppLifecycle {
    private val resume = mutableListOf<() -> Unit>()
    private val pause = mutableListOf<() -> Unit>()
    private val start = mutableListOf<() -> Unit>()
    private val stop = mutableListOf<() -> Unit>()
    private val enter = mutableListOf<() -> Unit>()
    private val leave = mutableListOf<() -> Unit>()

    private val newIntent = mutableListOf<(Intent) -> Unit>()
    private val created = mutableListOf<(Activity, Bundle?) -> Unit>()
    private val destroyed = mutableListOf<(Activity) -> Unit>()

    fun onResume(action: () -> Unit) = resume.add(action)
    fun onPause(action: () -> Unit) = pause.add(action)

    fun onStart(action: () -> Unit) = start.add(action)
    fun onStop(action: () -> Unit) = stop.add(action)

    fun onEnterApp(action: () -> Unit) = enter.add(action)
    fun onLeaveApp(action: () -> Unit) = leave.add(action)

    fun onNewIntent(action: (Intent) -> Unit) = newIntent.add(action)

    fun onActivityCreated(action: (Activity, Bundle?) -> Unit) = created.add(action)
    fun onActivityDestroyed(action: (Activity) -> Unit) = destroyed.add(action)


    internal fun resume() = resume.forEach { it() }
    internal fun pause() = pause.forEach { it() }

    internal fun start() = start.forEach { it() }
    internal fun stop() = stop.forEach { it() }

    internal fun enter() = enter.forEach { it() }
    internal fun leave() = leave.forEach { it() }

    internal fun newIntent(i: Intent) = newIntent.forEach { it(i) }
    internal fun created(a: Activity, b: Bundle?) = created.forEach { it(a, b) }
    internal fun destroyed(a: Activity) = destroyed.forEach { it(a) }
}


class LazyKotlinLifecycle : Application.ActivityLifecycleCallbacks {
    private var count = 0

    override fun onActivityCreated(a: Activity, b: Bundle?) {
        AppLifecycle.created(a, b)
    }

    override fun onActivityStarted(a: Activity) {
        AppActivityCount = ++count

        if (count == 1) {
            AppStarted = yes
            AppLifecycle.start()
            AppLifecycle.enter()
        }
    }

    override fun onActivityResumed(a: Activity) {
        if (a is ComponentActivity) AppActivity.it = a

        AppResumed = yes
        AppLifecycle.resume()
    }

    override fun onActivityPaused(a: Activity) {
        AppResumed = no
        AppLifecycle.pause()
    }

    override fun onActivityStopped(a: Activity) {
        AppActivityCount = --count

        if (count == 0) {
            AppStarted = no
            AppLifecycle.stop()
            AppLifecycle.leave()
        }
    }

    override fun onActivitySaveInstanceState(a: Activity, b: Bundle) {}

    override fun onActivityDestroyed(a: Activity) {
        if (AppActivity.it === a) AppActivity.it = null
        AppLifecycle.destroyed(a)
    }
}
