package com.lazy.kotlin.utils.apps   

import com.lazy.kotlin.*
import com.lazy.kotlin.utils.log.*
import com.lazy.kotlin.utils.classes.*
import com.lazy.kotlin.utils.*
import com.lazy.kotlin.ui.*
import com.lazy.kotlin.*
import android.app.*
import android.os.*
import android.content.*
import android.content.Intent
import java.lang.ref.WeakReference
import androidx.compose.ui.unit.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.*
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.runtime.setValue
import kotlinx.coroutines.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import androidx.core.view.*
import androidx.lifecycle.*


fun CloseMyApp() {
    AppActivity.it?.finishAffinity()
}

enum class WindErrors {
    UVST//UNSUPPORTED_VAR_SAVE_TYPE
}

