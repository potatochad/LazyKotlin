/* USAGE EXAMPLE
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //Better to call it in app class
        LazyKotlin.Init(this)//!!!

        setContent {
            LazyKotlin.InitOnSetContent()

            AppContent()//YOUR UI
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        OnNewIntent(intent)
    }
}
*/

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


internal lateinit var App: Context
internal lateinit var pkgMyApp: Str
internal lateinit var permission: ActivityResultLauncher<Str>
lateinit var AppNav: NavHostController

internal var AppH by mState(0.dp)
internal var AppW by mState(0.dp)
internal var AppLazyH by mState(0.dp)
internal var AppDensity by mState(0f)

//compose scope (lives as long as compose: not recommended)
lateinit var scope: CoroutineScope

//app scope (default)
lateinit var appScope: CoroutineScope

lateinit var appNonUIScope: CoroutineScope
lateinit var appWorker: OneWorker


//!!difficult to use ON PURPOSE. Activity should be used only when necessary
//*component activity, same as activity, just more UI features*
internal object AppActivity {
    private var activityRef: WeakReference<ComponentActivity>? = null

    var it: ComponentActivity?
        get() = activityRef?.get()
        set(value) {
            activityRef = value?.let { WeakReference(it) }
        }
}


object LazyKotlin {

    fun Init(activity: ComponentActivity) {

        App = activity.applicationContext
        AppActivity.it = activity
        pkgMyApp = App.packageName

        //permissions
        permission = activity.registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { granted ->
        }

        //workers
        appWorker = OneWorker()

        //app scopes
        appScope = CoroutineScope(
            SupervisorJob() + Dispatchers.Main.immediate
        )

        appNonUIScope = CoroutineScope(
            SupervisorJob() + Dispatchers.Default
        )

        //lifecycle
        activity.application.registerActivityLifecycleCallbacks(
            LazyKotlinLifecycle()
        )

    }

    @Composable
    fun InitOnSetContent() {

        AppDensity = LocalDensity.current.density
        scope = rememberCoroutineScope()

        AppNav = rememberNavController()

        AppH = LocalConfiguration.current.screenHeightDp.dp
        AppW = LocalConfiguration.current.screenWidthDp.dp
        AppLazyH = AppH

    }
}


//LIFECYCLE

internal fun OnResume() {

}

internal fun OnDestroyed(activity: Activity) {
    if (AppActivity.it === activity) {
        AppActivity.it = null
    }
}

internal fun OnLeaveApp() {

}

internal fun OnNewIntent(intent: Intent) {

}


//Even on activity delete keeps tracking
class LazyKotlinLifecycle : Application.ActivityLifecycleCallbacks {

    private var startedActivities = 0

    override fun onActivityCreated(
        activity: Activity,
        savedInstanceState: Bundle?
    ) {
    }

    override fun onActivityStarted(activity: Activity) {
        startedActivities++
    }

    override fun onActivityResumed(activity: Activity) {
        if (activity is ComponentActivity) {
            AppActivity.it = activity
        }

        OnResume()
    }

    override fun onActivityPaused(activity: Activity) {
    }

    override fun onActivityStopped(activity: Activity) {
        startedActivities--

        if (startedActivities <= 0) {
            startedActivities = 0
            OnLeaveApp()
        }
    }

    override fun onActivitySaveInstanceState(
        activity: Activity,
        outState: Bundle
    ) {
    }

    override fun onActivityDestroyed(activity: Activity) {
        OnDestroyed(activity)
    }

}
