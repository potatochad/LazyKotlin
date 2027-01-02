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
import com.lazy.kotlin.utils.log.*
import kotlin.reflect.KProperty0

fun <T> isInit(x: KProperty0<T>) = x.isLateinit && x.isInitialized


lateinit var App: Context
lateinit var pkgMyApp: Str
lateinit var permission: ActivityResultLauncher<Str>
lateinit var AppNav: NavHostController

var AppH by mState(0.dp)
var AppW by mState(0.dp)
var AppDensity by mState(0f)
internal var AppLazyH by mState(0.dp)

val myAppRes: Int by lazy { //only when need it
    App.applicationInfo.icon
}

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
		myAppRes = App.applicationInfo.icon
        pkgMyApp = App.packageName
		
        try {
			AppCrash.printLastCrash(app)
			AppCrash.install(app)
		} catch(e: Exception){
			log("Logging crashed: ${e.message}")
        }
        

        appWorker = OneWorker()
        appScope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)
        appNonUIScope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

        app.registerActivityLifecycleCallbacks(
            LazyKotlinLifecycle()
        )
    }

    fun InitActivity(activity: ComponentActivity) {
        AppActivity.it = activity
        
        permission = activity.registerForActivityResult(ActivityResultContracts.RequestPermission()) {} //needs an empty {} oddly   
    }

    @Composable
    fun InitOnSetContent() {
        AppDensity = Device.density
        AppH = Device.screenH
        AppW = Device.screenW

		AppLazyH = AppH - Device.bottomBarHeight()

        scope = rememberCoroutineScope()
        AppNav = rememberNavController()

        LaunchedEffect(Unit) {
            AppState.ui()
        }
    }
}



//------------ACTIVITY LIFECYCLE---------
internal var AppStarted = no
    private set

internal var AppResumed = no
    private set

internal var AppActivityCount = 0
    private set


//Dont call in compose!! Get infinite onX, and crashes app.
object AppState {
    private fun <T> events() = mutableListOf<T>()
    private fun <T> add(list: MutableList<T>, action: T) = list.add(action).let { this }
    private fun <T> call(list: List<T>, action: (T) -> Unit) = list.forEach(action)

    private val resume = events<() -> Unit>()
    private val pause = events<() -> Unit>()
    private val start = events<() -> Unit>()
    private val stop = events<() -> Unit>()
    private val enter = events<() -> Unit>()
    private val leave = events<() -> Unit>()
    private val uiEvents = events<() -> Unit>()

    private val created = events<(Activity, Bundle?) -> Unit>()
    private val destroyed = events<(Activity) -> Unit>()

    fun onResume(action: () -> Unit) = add(resume, action)
    fun onPause(action: () -> Unit) = add(pause, action)
    fun onStart(action: () -> Unit) = add(start, action)
    fun onStop(action: () -> Unit) = add(stop, action)
    fun onEnterApp(action: () -> Unit) = add(enter, action)
    fun onLeaveApp(action: () -> Unit) = add(leave, action)
    fun onActivityCreated(action: (Activity, Bundle?) -> Unit) = add(created, action)
    fun onActivityDestroyed(action: (Activity) -> Unit) = add(destroyed, action)
    fun onUI(action: () -> Unit) = add(uiEvents, action)

    internal fun resume() = call(resume) { it() }
    internal fun pause() = call(pause) { it() }
    internal fun start() = call(start) { it() }
    internal fun stop() = call(stop) { it() }
    internal fun enter() = call(enter) { it() }
    internal fun leave() = call(leave) { it() }
    internal fun created(a: Activity, b: Bundle?) = call(created) { it(a, b) }
    internal fun destroyed(a: Activity) = call(destroyed) { it(a) }
    internal fun ui() = call(uiEvents) { it() }
}


class LazyKotlinLifecycle : Application.ActivityLifecycleCallbacks {
    private var count = 0

    override fun onActivityCreated(a: Activity, b: Bundle?) = AppState.created(a, b)

    override fun onActivityStarted(a: Activity) {
        AppActivityCount = ++count

        if (count == 1) {
            AppStarted = yes
            AppState.start()
            AppState.enter()
        }
    }

    override fun onActivityResumed(a: Activity) {
        if (a is ComponentActivity) AppActivity.it = a
        AppResumed = yes
        AppState.resume()
    }

    override fun onActivityPaused(a: Activity) {
        AppResumed = no
        AppState.pause()
    }

    override fun onActivityStopped(a: Activity) {
        count = (count - 1).coerceAtLeast(0)
        AppActivityCount = count

        if (count == 0) {
            AppStarted = no
            AppState.stop()
            AppState.leave()
        }
    }

    override fun onActivitySaveInstanceState(a: Activity, b: Bundle) {}

    override fun onActivityDestroyed(a: Activity) {
        if (AppActivity.it === a) AppActivity.it = null
        AppState.destroyed(a)
    }
}



