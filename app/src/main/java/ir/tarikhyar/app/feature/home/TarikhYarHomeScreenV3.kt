package ir.tarikhyar.app.feature.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import ir.tarikhyar.app.AppScreen
import ir.tarikhyar.app.core.data.LocalDataRepository
import ir.tarikhyar.app.core.date.PersianCalendar
import ir.tarikhyar.app.core.format.PersianFormat
import java.time.LocalDate

/** Modern, RTL-first dashboard; all actions reuse the existing 2.0 navigation and local data. */
@Composable
fun TarikhYarHomeScreenV3(
    onNavigate: (AppScreen) -> Unit,
    onMenuClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = androidx.compose.ui.platform.LocalContext.current
    val gregorianToday = LocalDate.now()
    val today = PersianCalendar.fromGregorian(gregorianToday)
    val nextBirthday = LocalDataRepository.nextBirthday(context, today)
    val daysInYear = if (PersianCalendar.isLeapYear(today.year)) 366 else 365
    val dayNumber = (1 until today.month).sumOf { PersianCalendar.monthLength(today.year, it) } + today.day

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 14.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
    ) {
        item {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Surface(Modifier.size(46.dp), shape = RoundedCornerShape(16.dp), color = MaterialTheme.colorScheme.primaryContainer) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Rounded.CalendarMonth, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        }
                    }
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text("تاریخ‌یار", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold)
                        Text("تقویم لحظه‌های زندگی", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { onNavigate(AppScreen.NOTIFICATIONS) }) { Icon(Icons.Rounded.NotificationsNone, "اعلان‌ها") }
                    IconButton(onClick = { onNavigate(AppScreen.SETTINGS) }) { Icon(Icons.Rounded.Settings, "تنظیمات") }
                    IconButton(onClick = onMenuClick) { Icon(Icons.Rounded.Menu, "منوی برنامه") }
                }
            }
        }
        item {
            Box(
                Modifier.fillMaxWidth().clip(RoundedCornerShape(30.dp))
                    .background(Brush.linearGradient(listOf(MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.primary.copy(alpha = 0.82f), Color(0xFF7D3E76))))
                    .padding(22.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(PersianFormat.weekday(gregorianToday.dayOfWeek), style = MaterialTheme.typography.titleMedium, color = Color.White.copy(alpha = 0.88f))
                    Text(PersianFormat.persianDate(today), style = MaterialTheme.typography.headlineMedium, color = Color.White, fontWeight = FontWeight.ExtraBold)
                    Text(PersianFormat.gregorian(gregorianToday), style = MaterialTheme.typography.bodyMedium, color = Color.White.copy(alpha = 0.82f))
                    Spacer(Modifier.height(6.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                        DateStat("روز سال", PersianFormat.number(dayNumber.toLong()), Modifier.weight(1f))
                        DateStat("مانده تا نوروز", PersianFormat.number((daysInYear - dayNumber).toLong()), Modifier.weight(1f))
                    }
                }
            }
        }
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                SectionHeading("دسترسی سریع", "ابزارهای پرکاربرد شما")
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                    QuickAction("محاسبه سن", "سن دقیق و تولد بعدی", Icons.Rounded.Cake, Modifier.weight(1f)) { onNavigate(AppScreen.AGE) }
                    QuickAction("تقویم", "ماه‌ها و مناسبت‌ها", Icons.Rounded.CalendarMonth, Modifier.weight(1f)) { onNavigate(AppScreen.CALENDAR) }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                    QuickAction("پروفایل‌ها", "خانواده و دوستان", Icons.Rounded.Person, Modifier.weight(1f)) { onNavigate(AppScreen.PROFILES) }
                    QuickAction("مناسبت‌ها", "رویدادهای شخصی", Icons.Rounded.Event, Modifier.weight(1f)) { onNavigate(AppScreen.PERSONAL_EVENTS) }
                }
            }
        }
        if (nextBirthday != null) {
            item {
                val (profile, days) = nextBirthday
                Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)) {
                    Row(Modifier.padding(18.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                        Surface(shape = CircleShape, color = MaterialTheme.colorScheme.surface, modifier = Modifier.size(48.dp)) {
                            Box(contentAlignment = Alignment.Center) { Icon(Icons.Rounded.Cake, null, tint = MaterialTheme.colorScheme.primary) }
                        }
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text("تولد بعدی", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSecondaryContainer)
                            Text(profile.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text(if (days == 0) "امروز روز تولدشه!" else PersianFormat.number(days.toLong()) + " روز تا تولد", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSecondaryContainer)
                        }
                    }
                }
            }
        }
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                SectionHeading("همه ابزارها", "برای محاسبه و مدیریت تاریخ")
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                    QuickAction("اطلاعات تولد", "شمسی، میلادی و قمری", Icons.Rounded.Cake, Modifier.weight(1f)) { onNavigate(AppScreen.BIRTH_INFO) }
                    QuickAction("اختلاف تاریخ", "فاصله دقیق دو تاریخ", Icons.Rounded.Timelapse, Modifier.weight(1f)) { onNavigate(AppScreen.DIFFERENCE) }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                    QuickAction("تبدیل تاریخ", "شمسی و میلادی", Icons.Rounded.SwapHoriz, Modifier.weight(1f)) { onNavigate(AppScreen.TOOLS) }
                    QuickAction("ابزارهای حرفه‌ای", "روز کاری و شمارش معکوس", Icons.Rounded.Event, Modifier.weight(1f)) { onNavigate(AppScreen.PRO_TOOLS) }
                }
            }
        }
        item {
            Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(22.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
                Text("تاریخ‌یار؛ ساده‌تر برنامه‌ریزی کن، هیچ مناسبت مهمی را از دست نده.", Modifier.fillMaxWidth().padding(18.dp), style = MaterialTheme.typography.bodyMedium, textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
private fun SectionHeading(title: String, subtitle: String) {
    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
        Text(title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun QuickAction(title: String, subtitle: String, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Card(modifier = modifier.clickable(onClick = onClick), shape = RoundedCornerShape(22.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)) {
        Column(Modifier.fillMaxWidth().padding(15.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Surface(Modifier.size(42.dp), shape = RoundedCornerShape(14.dp), color = MaterialTheme.colorScheme.primaryContainer) {
                Box(contentAlignment = Alignment.Center) { Icon(icon, null, tint = MaterialTheme.colorScheme.primary) }
            }
            Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun DateStat(label: String, value: String, modifier: Modifier = Modifier) {
    Surface(modifier = modifier, shape = RoundedCornerShape(16.dp), color = Color.White.copy(alpha = 0.16f)) {
        Column(Modifier.padding(horizontal = 12.dp, vertical = 10.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(label, style = MaterialTheme.typography.labelSmall, color = Color.White.copy(alpha = 0.84f))
            Text(value, style = MaterialTheme.typography.titleMedium, color = Color.White, fontWeight = FontWeight.Bold)
        }
    }
}
