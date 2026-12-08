package com.glassstudio.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { GlassStudioScreen() }
    }
}
private val Ink = Color(0xFF080D18)
private val Glass = Color(0x26FFFFFF)
private val Muted = Color(0xFFB7C4D8)

@Composable
fun GlassStudioScreen() {
    MaterialTheme(colorScheme = darkColorScheme(background = Ink, surface = Color(0xFF121B2B), primary = Color(0xFF9DD9FF))) {
        Box(Modifier.fillMaxSize().background(Brush.linearGradient(listOf(Color(0xFF172D49), Ink, Color(0xFF252044))))) {
            LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(22.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                item {
                    Text("GLASS STUDIO", color = Color(0xFF9DD9FF), fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 3.sp)
                    Spacer(Modifier.height(8.dp))
                    Text("Твой экран.\nТвои правила.", color = Color.White, fontSize = 32.sp, fontWeight = FontWeight.Bold, lineHeight = 38.sp)
                    Spacer(Modifier.height(8.dp))
                    Text("Коллекция стеклянных виджетов для Android", color = Muted, fontSize = 14.sp)
                }
                item { FeaturedClock() }
                item { Text("МОИ ВИДЖЕТЫ", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp) }
                item { WidgetTile("🔋", "Glass Battery", "Реальный уровень заряда", "Добавь через меню виджетов") }
                item { WidgetTile("📅", "Glass Calendar", "Дата и день недели", "Добавь через меню виджетов") }
                item { WidgetTile("🌤️", "Glass Weather", "Карточка погоды", "Подключение прогноза — следующий этап") }
                item { WidgetTile("🎵", "Glass Music", "Музыкальная карточка", "Интеграция с плеером — следующий этап") }
                item {
                    Surface(color = Glass, shape = RoundedCornerShape(22.dp), modifier = Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(18.dp)) {
                            Text("Как добавить виджет", color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 17.sp)
                            Spacer(Modifier.height(8.dp))
                            Text("Зажми пустое место на рабочем столе → Виджеты → Glass Studio → выбери виджет и перетащи его на экран.", color = Muted, fontSize = 14.sp, lineHeight = 21.sp)
                        }
                    }
                }
                item { Text("GLASS STUDIO  •  VERSION 1.0", color = Color(0xFF71829B), fontSize = 10.sp, modifier = Modifier.padding(vertical = 8.dp)) }
            }
        }
    }
}
@Composable
private fun FeaturedClock() {
    Surface(color = Color(0x30FFFFFF), shape = RoundedCornerShape(28.dp), modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(22.dp)) {
            Text("LIVE WIDGET PREVIEW", color = Color(0xFFB7DFFF), fontSize = 10.sp, letterSpacing = 2.sp)
            Spacer(Modifier.height(10.dp))
            Text("09:41", color = Color.White, fontSize = 54.sp, fontWeight = FontWeight.Light)
            Text("ПРЕДПРОСМОТР ВИДЖЕТА", color = Muted, fontSize = 11.sp, letterSpacing = 1.sp)
        }
    }
}
@Composable
private fun WidgetTile(icon: String, title: String, subtitle: String, hint: String) {
    Surface(color = Glass, shape = RoundedCornerShape(22.dp), modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(icon, fontSize = 28.sp)
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(title, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
                Text(subtitle, color = Muted, fontSize = 12.sp)
                Spacer(Modifier.height(5.dp))
                Text(hint, color = Color(0xFF9DD9FF), fontSize = 11.sp)
            }
        }
    }
}
