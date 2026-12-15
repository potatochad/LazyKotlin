/*
NavGraph {
    default("Main") { Main() }
    url("Settings") { Settings() }
    popup("AllowAppUsage") { AllowAppUsage() }
}


....
setContent{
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
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.background
import androidx.compose.material3.Text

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


private var graph by mutableStateOf(NavSetup())
private var graphError by mutableStateOf("")

// Register screens from anywhere
fun NavGraph(setup: NavSetup.() -> Unit) {
    try {
        graph = NavSetup().apply(setup)
        graphError = ""
    } catch (e: Throwable) {
        graphError = e.stackTraceToString()
    }
}

// Display navigation
@Composable
fun NavScreen(nav: Nav = AppNav) {
    var ready by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        while (graph.start.isEmpty() && graphError.isEmpty()) {
            delay(100)
        }
        ready = true
    }

    if (!ready) {
        Box(Modifier.fillMaxSize())
    } else if (graphError.isNotEmpty()) {
        NavError(graphError)
    } else {
        NavHost(
            navController = nav,
            startDestination = graph.start
        ) {
            graph.build(this)
        }
    }
}

// White error screen
@Composable
private fun NavError(error: Str) {
    Column(
        Modifier
            .fillMaxSize()
            .background(Color.White)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = "NAVIGATION ERROR\n\n$error",
            color = Color.Black
        )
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




