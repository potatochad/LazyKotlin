package com.lazy.kotlin.utils

import com.lazy.kotlin.utils.classes.*
import androidx.compose.runtime.*
import com.lazy.kotlin.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import java.time.LocalDate
import com.lazy.kotlin.utils.save.*


fun Time(s: Int, pattern: Str = "HH:MM:SS"): Str {
    val h = s / 3600
    val m = (s % 3600) / 60
    val sec = s % 60

    return pattern
        .replace("HH", "%02d".format(h))
        .replace("H", h.toString())
        .replace("MM", "%02d".format(m))
        .replace("M", m.toString())
        .replace("SS", "%02d".format(sec))
        .replace("S", sec.toString())
}



fun now() = System.currentTimeMillis()
fun currentDate(): Str = LocalDate.now().toString()
fun TimeMillis() = System.currentTimeMillis()

var lastDate by s("")

fun isNewDay(): Bool {
	if (lastDate == "") { lastDate = "${LocalDate.now()}"}
	
	val today = "${LocalDate.now()}"
	if (today != lastDate) {
		lastDate = today
		return yes
	}
	return no
}

@Composable
fun taskDueToday(x: Schedule): Bool {
	var date = lastDate //"${LocalDate.now()}"
	val todayWeekDay = toWeekDay(date) // "MO", "TU", etc.
	
	var show by r(no)

	if (date.isBefore(x.startDate)) return no 
	
	show = when (x.type) {
        "WEEKLY" -> {
            val scheduledDays = x.daysOfWeek.split(" ")
            todayWeekDay in scheduledDays// if in
        }
		"MONTHLY" -> no
		"YEARLY" -> no
		"CUSTOM" -> no
        else -> no
	}

	return show
	
}




@kotlinx.serialization.Serializable
data class Schedule(
    var type: Str = "", // WEEKLY MONTHLY YEARLY CUSTOM
    var every: Int = 1, // every 1 day, every 2 weeks
    var daysOfWeek: Str = "MO TU WE TH FR SA SU", // only for weekly: MO TU WE TH FR SA SU   
    var startDate: Str = currentDate(), // 2020-11-29
)


