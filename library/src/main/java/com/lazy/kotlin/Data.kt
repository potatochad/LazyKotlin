package com.lazy.kotlin

import com.lazy.kotlin.utils.save.list.*
import com.lazy.kotlin.utils.log.*
import com.lazy.kotlin.utils.save.*
import com.lazy.kotlin.utils.apps.*
import com.lazy.kotlin.utils.navigation.*
import com.lazy.kotlin.utils.classes.*
import com.lazy.kotlin.*
import com.lazy.kotlin.utils.*
import com.lazy.kotlin.ui.*
import android.os.Build
import android.content.Intent
import androidx.annotation.RequiresApi
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.foundation.text.selection.*
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavGraphBuilder
import kotlinx.serialization.*
import com.google.android.gms.location.*
import com.google.maps.android.compose.*
import kotlinx.coroutines.delay


//!! Global var that shouldnt be saved
var defaultScreen by mState("Main")
var SettingsItemCardColor = Color(0xFF121212)


//Called on New Day
fun newDay() {  
	
}

/*! NEVER move bar and lists to another FOLDER, or other file
aka....got some functions in datatools, that though a bit tantrum...
yea....i cant figure out how fix it or rewire it...(kinda lazy--i made it long ago dont remember what did)
*/
/*
object Bar {
    
	var appCrashed by s(no)
	var lastDate by s("")
	var leftApp by s(no)
	var encryptedBackup by s(yes) 
	var noUninstall by s(no)
	var logs = sList<Str>("logs")
	
	var Url by s("https://google.com")
	
}
*/



