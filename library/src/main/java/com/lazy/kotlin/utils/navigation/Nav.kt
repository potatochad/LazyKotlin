/*
NavGraph {
    default("Main") { Main() }
    url("Settings") { Settings() }
    popup("AllowAppUsage") { AllowAppUsage() }
}

@Composable
fun App() {
    NavScreen()
}

goTo("Settings")
navBack()
*/
package com.lazy.kotlin.utils.navigation 

import com.lazy.kotlin.utils.apps.*
import com.lazy.kotlin.*
import com.lazy.kotlin.utils.*
import androidx.compose.runtime.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import android.os.*
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.*
import androidx.navigation.compose.*
import androidx.annotation.RequiresApi
import kotlinx.coroutines.launch
import kotlinx.coroutines.delay


typealias Nav = NavHostController
typealias NavBuilder = NavGraphBuilder
typealias NavUI = @Composable (NavBackStackEntry) -> Unit

class NavSetup {
    var start = ""
    private val screens = mutableListOf<NavGraphBuilder.() -> Unit>()

    fun default(route: Str, UI: NavUI) {
        start = route
        url(route, UI)
    }

    fun url(route: Str, UI: NavUI) {
        screens.add {
            composable(route) { UI(it) }
        }
    }

    fun popup(route: Str, UI: NavUI) {
        screens.add {
            dialog(route) { UI(it) }
        }
    }

    internal fun build(nav: NavGraphBuilder) {
        check(start.isNotEmpty()) { "Set a default screen first!" }
        screens.forEach { it(nav) }
    }
}

private var graph = NavSetup()

// Register screens from anywhere
fun NavGraph(setup: NavSetup.() -> Unit) {
    graph = NavSetup().apply(setup)
}

// Display navigation inside Compose
@Composable
fun NavScreen(nav: Nav = AppNav) {
    NavHost(
        navController = nav,
        startDestination = graph.start
    ) {
        graph.build(this)
    }
}

fun navBack() {
    AppNav.popBackStack()
}

inline fun <reified T> NavBackStackEntry.url(key: Str): T? {
    val v = arguments?.get(key)
    if (v == "_") return null
    return v as? T
}

var AppNavUrlChanged by mState(no)


fun goTo(route: Str) {
    scope.launch {
        AppNavUrlChanged = yes
        AppNav.navigate(route)
        delay(1000)
        AppNavUrlChanged = no
    }
}

fun pop(route: Str) {
    AppNav.navigate(route)
}
