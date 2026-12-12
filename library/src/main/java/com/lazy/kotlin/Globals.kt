package com.lazy.kotlin            

import com.lazy.kotlin.utils.*
import android.app.*
import androidx.compose.ui.unit.*
import androidx.compose.runtime.*
import android.os.*
import android.content.*
import androidx.compose.ui.platform.*
import kotlinx.coroutines.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.getValue
import android.content.Intent
import androidx.navigation.NavHostController
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.rememberNavController
import androidx.compose.ui.platform.LocalConfiguration
import androidx.core.view.*
import androidx.lifecycle.*
import java.lang.ref.WeakReference
import android.app.Activity
import android.app.Application
import android.os.Bundle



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
    
    fun Init(activity: Activity) {
        App = activity.applicationContext
        // AppActivity.it = activity
        pkgMyApp = App.packageName

		/*
		activity.application.registerActivityLifecycleCallbacks(
			LazyKotlinLifecycle()
		)
		*/

		/*
        permission = activity.registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        )
		*/
        appWorker = OneWorker()

        //appScope = activity.lifecycleScope
		appNonUIScope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
		

		/*
        try {
			AppCrash.printLastCrash(App)
			AppCrash.install(App)
		} catch(e: Exception){
			Vlog("Logs crashed: ${e.message}")
        }
		*/

        

        //HandleIntent(intent)
		
		//AppStart_beforeUI()
        
    }

	@Composable
    fun InitOnSetContent(){
        AppDensity = LocalDensity.current.density
		scope = rememberCoroutineScope()

		AppNav = rememberNavController()
		AppH = LocalConfiguration.current.screenHeightDp.dp
		AppW = LocalConfiguration.current.screenWidthDp.dp
		//AppLazyH = AppH - Device.bottomBarHeight()

		
    }
}


internal fun OnResume(){
	
}
/*
internal fun OnDestroyed(){
	// prevents accidentally clearing a newer Activity.
	if (AppActivity.it === this) {
		AppActivity.it = null
	}
}
*/
internal fun OnLeaveApp(){
	
}
internal fun OnNewIntent(intent: Intent){
	//HandleIntent(intent)
}



//Even on activity delete keeps tracking
/*
class LazyKotlinLifecycle : Application.ActivityLifecycleCallbacks {
    override fun onActivityCreated(
        activity: Activity,
        savedInstanceState: Bundle?
    ) {
        OnCreated(activity, savedInstanceState)
    }

    override fun onActivityStarted(activity: Activity) {
        OnStarted(activity)
    }

    override fun onActivityResumed(activity: Activity) {
        OnResume(activity)
    }

    override fun onActivityPaused(activity: Activity) {
        OnPaused(activity)
    }

    override fun onActivityStopped(activity: Activity) {
        OnStopped(activity)
    }

    override fun onActivitySaveInstanceState(
        activity: Activity,
        outState: Bundle
    ) {
        OnSaveInstanceState(activity, outState)
    }

    override fun onActivityDestroyed(activity: Activity) {
        OnDestroyed(activity)
    }
	
}
*/

/*
class AppUI : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

		WindowCompat.enableEdgeToEdge(window)
		
		AppActivity.it = this
		App = this.applicationContext
		appScope = lifecycleScope
		appNonUIScope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
		
		permission = registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { granted ->
            log("permission granted?: $granted")
		}
		
		HandleIntent(intent)
		
		AppStart_beforeUI()
		

        setContent { 
			AppDensity = LocalDensity.current.density
			scope = rememberCoroutineScope()

			AppNav = rememberNavController()
			AppH = LocalConfiguration.current.screenHeightDp.dp
			AppW = LocalConfiguration.current.screenWidthDp.dp
			AppLazyH = AppH - Device.bottomBarHeight()

			Bar.userLocation = toLatLng(Bar.userLatLng)
			
			BottomAppBarPadding{
				AppContent()
			}
			
        }
    }
}
*/




