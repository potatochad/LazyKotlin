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

internal lateinit var App: Context
internal lateinit var pkgMyApp: Str
internal lateinit var permission: ActivityResultLauncher<Str>



object LazyKotlin {
    
    fun Init(context: Context) {
        App = context.applicationContext
        pkgMyApp = App.packageName

        permission = registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        )
        
    }
}









