package com.glassstudio.app

import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.BatteryManager
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Column
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.padding
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private val glassBg = ColorProvider(Color(0xE6192638))
private val whiteText = ColorProvider(Color.White)
private val blueText = ColorProvider(Color(0xFF9DD9FF))
private val mutedText = ColorProvider(Color(0xFFB7C4D8))

class ClockWidget : GlanceAppWidget() {
    override suspend fun provideGlance(context: Context, id: GlanceId) {
        provideContent {
            Column(GlanceModifier.fillMaxSize().background(glassBg).padding(16.dp), verticalAlignment = Alignment.Vertical.CenterVertically) {
                Text(SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date()), style = TextStyle(color = whiteText, fontSize = 32.sp))
                Text(SimpleDateFormat("EEEE, d MMMM", Locale.getDefault()).format(Date()), style = TextStyle(color = mutedText, fontSize = 12.sp))
            }
        }
    }
}
class BatteryWidget : GlanceAppWidget() {
    override suspend fun provideGlance(context: Context, id: GlanceId) {
        val battery = context.registerReceiver(null, IntentFilter(Intent.ACTION_BATTERY_CHANGED))
        val level = battery?.getIntExtra(BatteryManager.EXTRA_LEVEL, -1) ?: -1
        val scale = battery?.getIntExtra(BatteryManager.EXTRA_SCALE, 100) ?: 100
        val percent = if (level >= 0 && scale > 0) level * 100 / scale else 0
        provideContent {
            Column(GlanceModifier.fillMaxSize().background(glassBg).padding(16.dp), verticalAlignment = Alignment.Vertical.CenterVertically) {
                Text("BATTERY", style = TextStyle(color = blueText, fontSize = 11.sp))
                Text("$percent%", style = TextStyle(color = whiteText, fontSize = 30.sp))
                Text("Уровень заряда", style = TextStyle(color = mutedText, fontSize = 11.sp))
            }
        }
    }
}
class CalendarWidget : GlanceAppWidget() {
    override suspend fun provideGlance(context: Context, id: GlanceId) {
        val day = SimpleDateFormat("d", Locale.getDefault()).format(Date())
        val month = SimpleDateFormat("MMMM", Locale.getDefault()).format(Date())
        val weekday = SimpleDateFormat("EEEE", Locale.getDefault()).format(Date())
        provideContent {
            Column(GlanceModifier.fillMaxSize().background(glassBg).padding(16.dp), verticalAlignment = Alignment.Vertical.CenterVertically) {
                Text(weekday.uppercase(), style = TextStyle(color = blueText, fontSize = 11.sp))
                Text(day, style = TextStyle(color = whiteText, fontSize = 32.sp))
                Text(month, style = TextStyle(color = mutedText, fontSize = 12.sp))
            }
        }
    }
}
class ClockWidgetReceiver : GlanceAppWidgetReceiver() { override val glanceAppWidget = ClockWidget() }
class BatteryWidgetReceiver : GlanceAppWidgetReceiver() { override val glanceAppWidget = BatteryWidget() }
class CalendarWidgetReceiver : GlanceAppWidgetReceiver() { override val glanceAppWidget = CalendarWidget() }
