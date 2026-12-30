package com.lazy.kotlin.utils      

import com.lazy.kotlin.utils.log.*
import com.lazy.kotlin.utils.*
import android.os.*
import android.content.*
import android.content.Intent
import android.content.ClipData
import android.content.ClipboardManager
import android.provider.Settings
import androidx.compose.foundation.layout.*
import androidx.compose.ui.platform.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.*
import kotlin.collections.*
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalConfiguration
import com.lazy.kotlin.*
import android.media.AudioManager


object Device {
    val density @Composable get() = LocalDensity.current.density
    val screenH @Composable get() = LocalConfiguration.current.screenHeightDp.dp
    val screenW @Composable get() = LocalConfiguration.current.screenWidthDp.dp

	
    @Composable
    fun bottomBarHeight(): Dp {
        val insets = WindowInsets.navigationBars
        return with(LocalDensity.current) {
            insets.getBottom(this).toDp()
        }
    }
	fun volume(volume: Int) {
        val audio = App.getSystemService(Context.AUDIO_SERVICE) as AudioManager
        audio.setStreamVolume(
            AudioManager.STREAM_MUSIC,
            volume.coerceIn(0, audio.getStreamMaxVolume(AudioManager.STREAM_MUSIC)),
            0
        )
	}
}


@Composable
fun StatusBarHeight(): Int {
    val insets = WindowInsets.statusBars.asPaddingValues()
    val density = LocalDensity.current
    return with(density) { insets.calculateTopPadding().toPx().toInt() }
}

fun CopyToClipboard(txt: Str) {
	val clipboard = App.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
	val clip = ClipData.newPlainText("label", txt)
	clipboard.setPrimaryClip(clip)
}


fun SendEmail(
	recipient: Str = "productivity.shield@gmail.com",
	subject: Str = "Support Request – App Issue",
	includePhoneInfo: Bool = yes,
	prefillMessage: Str = "I'm experiencing the following issue with the app:\n\n",
) {
	val body = buildString {
		appendLine()
		if (includePhoneInfo) {
			appendLine("Phone Info:")
			appendLine("• Manufacturer: ${Build.MANUFACTURER}")
			appendLine("• Model: ${Build.MODEL}")
			appendLine("• Android Version: ${Build.VERSION.RELEASE} (SDK ${Build.VERSION.SDK_INT})")
			appendLine()
		}
		append(prefillMessage)
	}

	val intent = Intent(Intent.ACTION_SEND).apply {
		type = "message/rfc822"
		putExtra(Intent.EXTRA_EMAIL, arrayOf(recipient))
		putExtra(Intent.EXTRA_SUBJECT, subject)
		putExtra(Intent.EXTRA_TEXT, body)
	}

	val chooser = Intent.createChooser(intent, "Send Email").apply {
		flags = Intent.FLAG_ACTIVITY_NEW_TASK
	}

	startActivity(chooser)
}


//THISS MIGHT BE INVERTING COLOURS (BASED ON USER SETTINGS THAT ACTUALLY MAKING DEVICE MONOCROME, (IDKKK)
fun DeviceGray(enabled: Bool = true) {
    if (Permission.writeSecureSettings()) {
        Settings.Secure.putInt(
            App.contentResolver,
            "accessibility_display_daltonizer",
            0
        )

        Settings.Secure.putInt(
            App.contentResolver,
            "accessibility_display_daltonizer_enabled",
            if (enabled) 1 else 0
        )
    } else {
        log("Write secure settings permission: false")
    }
}

fun DeviceGray(amount: Float) {
    val value = amount.coerceIn(0f, 1f)

    if (Permission.writeSecureSettings()) {

        // 0% grayscale = identity
        // 100% grayscale = full grayscale
        //
        // Interpolate between them:
        //
        // R' = R * (1 - amount) + Gray * amount
        // G' = G * (1 - amount) + Gray * amount
        // B' = B * (1 - amount) + Gray * amount

        val inverse = 1f - value

        val r = 0.2126f * value
        val g = 0.7152f * value
        val b = 0.0722f * value

        val matrix = floatArrayOf(
            inverse + r, g,         b,         0f,
            r,           inverse + g, b,       0f,
            r,           g,         inverse + b, 0f,
            0f,          0f,        0f,          1f
        )

        val matrixString = matrix.joinToString(",")

        Settings.Secure.putString(
            App.contentResolver,
            "accessibility_display_color_matrix",
            matrixString
        )

        // Don't enable the daltonizer itself.
        Settings.Secure.putInt(
            App.contentResolver,
            "accessibility_display_daltonizer_enabled",
            0
        )

    } else {
        log("Write secure settings permission: false")
    }
}



