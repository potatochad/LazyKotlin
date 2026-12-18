package com.lazy.kotlin.ui

import com.lazy.kotlin.utils.apps.*
import com.lazy.kotlin.utils.classes.*
import com.lazy.kotlin.utils.string.*
import com.lazy.kotlin.utils.*
import androidx.compose.ui.unit.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import android.graphics.drawable.Drawable
import androidx.compose.ui.geometry.*
import androidx.compose.ui.graphics.drawscope.*
import com.lazy.kotlin.*



@Composable 
fun RuleCard(
    txt: Str,
    ui: ui,
){
   LazyCard(corners = 8){
      Text(txt.size(17).bold())
      ui()
   }
}

@Composable
fun BottomAppBarPadding(ui: ui){
	LazzyColumn {
		LazzyColumn(Mod.h(AppLazyH)){
			ui()
		}
		LazzyColumn(Mod.h(Device.bottomBarHeight()).black()){}
	}
}



@Composable
fun EmptyBox(
	text: Str = "No Items",
	icon: icon = Icons.Default.Block,
	iconSize: Dp = 70.dp,
	textSize: Int = 18,
	color: Color = Color.Gray,
) {
	Column(
		Mod.maxS(),
		verticalArrangement = Arrangement.Center,
		horizontalAlignment = Alignment.CenterHorizontally,
	) {
		Icon(icon, iconSize, color = color)
	
		move(8)
		Text(text.size(textSize).color(color))
	}
}

@Composable
fun MenuHeader(
	title: Str = "Wind",
	iconRes: Int = myAppRes,
	iconSize: Dp = 60.dp,
	iconTint: Color = Color(0xFFFFD700),
	titleSize: Int = 28,
	topPadding: Dp = 8.dp,
	bottomPadding: Dp = 20.dp,
	StartPaddingRemove: Int = 40,
) {
	val safeStartPadding = max(0.dp, (AppW+60.dp) / 4 - StartPaddingRemove.dp)

	Column(
		Modifier.space(start = safeStartPadding),
		horizontalAlignment = Alignment.CenterHorizontally,
	) {
		move(h = topPadding)

		Icon(
			iconRes,
			color = iconTint,
			size = iconSize,
		)
		move(4)
		Text(title.size(titleSize))
        move(h = bottomPadding)
	}
}

@Composable
fun ProgressIcon(
	icon: Drawable?,              
	progress: Float,
) {
	val ringColor = ProgressColor(progress)

	Ring(
		color = ringColor,
		progress = progress,
		ContentPadding = -3,
	) {
		Box(contentAlignment = Alignment.Center) {
			LazyImage(icon)

			Canvas(
				modifier = Mod
					.matchParentSize()
					.space(4)
			) {
				drawArc(
					color = Color(0xFF171717),   // ~10% darker overlay
					startAngle = 0f,
					sweepAngle = 360f,
					useCenter = false,
					style = Stroke(width = 2.dp.toPx())
				)
			}
		}
	}
}

@Composable
fun Ring(
	color: Color,
	strokeWidth: Int = 3,
	progress: Float = 1f,
	ContentPadding: Int = 1,
	strokeCap: StrokeCap = StrokeCap.Butt,
	content: uiBox
) {
	Box(
		contentAlignment = Alignment.Center,
	) {
		Canvas(modifier = Mod.matchParentSize()) {
			val stroke = Stroke(width = strokeWidth.dp.toPx(), cap = strokeCap)
			val radius = size.minDimension / 2
			val topLeft = Offset(center.x - radius, center.y - radius)

			drawCircle(             
				color = Color.Black.copy(alpha = 0.1f), // faint dark circle
				radius = radius,                         // radius of the circle
			)
			drawArc(
				color = color,
				startAngle = -90f,
				sweepAngle = -360f * progress,
				useCenter = no,
				topLeft = topLeft,
				size = Size(radius * 2, radius * 2),
				style = stroke,
			)
		}
		Box(Mod.space(strokeWidth+ContentPadding)) {
			content()
		}
	}
}




