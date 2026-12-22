package com.example.yellowwallet

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF222222)
private val Muted = Color(0xFF777777)
private val Yellow = Color(0xFFFFD400)
private val Page = Color(0xFFF5F5F5)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { WalletApp() }
    }
}

@Composable
fun WalletApp() {
    var tab by remember { mutableStateOf(0) }
    MaterialTheme {
        Scaffold(
            containerColor = Page,
            bottomBar = {
                NavigationBar(containerColor = Color.White) {
                    NavigationBarItem(selected = tab == 0, onClick = { tab = 0 },
                        icon = { Icon(Icons.Default.AccountBalanceWallet, null) }, label = { Text("Главная") })
                    NavigationBarItem(selected = tab == 1, onClick = { tab = 1 },
                        icon = { Icon(Icons.Default.History, null) }, label = { Text("История") })
                    NavigationBarItem(selected = tab == 2, onClick = { tab = 2 },
                        icon = { Icon(Icons.Default.CalendarMonth, null) }, label = { Text("График") })
                }
            }
        ) { pad ->
            Column(Modifier.fillMaxSize().padding(pad)) {
                DemoBanner()
                when (tab) {
                    0 -> HomeScreen(onHistory = { tab = 1 }, onSchedule = { tab = 2 })
                    1 -> HistoryScreen()
                    else -> ScheduleScreen()
                }
            }
        }
    }
}

@Composable
fun DemoBanner() {
    Row(
        Modifier.fillMaxWidth().background(Color(0xFF292929)).padding(horizontal = 16.dp, vertical = 7.dp),
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center
    ) {
        Text("УЧЕБНЫЙ МАКЕТ · НЕ ФИНАНСОВЫЙ СЕРВИС", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun HomeScreen(onHistory: () -> Unit, onSchedule: () -> Unit) {
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item {
            Text("Мой кошелёк", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = Ink)
            Text("Демонстрационный интерфейс", color = Muted, fontSize = 13.sp)
        }
        item {
            Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Yellow)) {
                Column(Modifier.fillMaxWidth().padding(20.dp)) {
                    Text("Баланс", color = Ink.copy(alpha = .7f), fontSize = 14.sp)
                    Text("80 000 ₽", color = Ink, fontSize = 34.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(14.dp))
                    HorizontalDivider(color = Ink.copy(alpha = .15f))
                    Spacer(Modifier.height(12.dp))
                    Text("Общая доступная сумма", color = Ink.copy(alpha = .7f), fontSize = 13.sp)
                    Text("95 000 ₽", color = Ink, fontSize = 23.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
        item {
            Card(shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                Row(Modifier.fillMaxWidth().padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.CreditCard, null, tint = Ink, modifier = Modifier.size(30.dp))
                    Spacer(Modifier.width(14.dp))
                    Column(Modifier.weight(1f)) {
                        Text("Сплит", fontWeight = FontWeight.Bold, fontSize = 17.sp)
                        Text("Демонстрационный платёжный план", color = Muted, fontSize = 12.sp)
                    }
                    Text("4 790 ₽", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                }
            }
        }
        item {
            Text("Платёж каждый месяц — 5-го числа", color = Muted, fontSize = 13.sp)
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(onClick = onHistory, colors = ButtonDefaults.buttonColors(containerColor = Ink), modifier = Modifier.weight(1f)) {
                    Text("История")
                }
                OutlinedButton(onClick = onSchedule, modifier = Modifier.weight(1f)) { Text("График") }
            }
        }
        item { Text("Все суммы и операции на этом экране вымышлены и не связаны с Яндексом или банком.", color = Muted, fontSize = 11.sp) }
    }
}

private val pastPayments = listOf(
    "05.04.2026", "05.05.2026", "05.06.2026", "05.07.2026", "05.08.2026",
    "05.09.2026", "05.10.2026", "05.11.2026", "05.12.2026"
)
private val futurePayments = listOf(
    "05.01.2027", "05.02.2027", "05.03.2027", "05.04.2027",
    "05.05.2027", "05.06.2027", "05.07.2027", "05.08.2027"
)

@Composable
fun HistoryScreen() {
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("История платежей", fontSize = 25.sp, fontWeight = FontWeight.Bold, color = Ink)
        Text("Демонстрационные записи · 9 месяцев", color = Muted, fontSize = 13.sp)
        Spacer(Modifier.height(12.dp))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(pastPayments) { date -> PaymentRow(date, "Оплата по плану", "-4 790 ₽") }
        }
    }
}

@Composable
fun ScheduleScreen() {
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("График платежей", fontSize = 25.sp, fontWeight = FontWeight.Bold, color = Ink)
        Text("Будущие демонстрационные платежи", color = Muted, fontSize = 13.sp)
        Spacer(Modifier.height(12.dp))
        Card(shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
            Column(Modifier.padding(16.dp)) {
                Text("Ежемесячный платёж", color = Muted, fontSize = 13.sp)
                Text("4 790 ₽", fontSize = 28.sp, fontWeight = FontWeight.Bold)
                Text("Всего до августа 2027: 38 320 ₽", color = Muted, fontSize = 12.sp)
            }
        }
        Spacer(Modifier.height(12.dp))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(futurePayments) { date -> PaymentRow(date, "Запланированный платёж", "4 790 ₽") }
        }
    }
}

@Composable
fun PaymentRow(date: String, subtitle: String, amount: String) {
    Card(shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Row(Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(40.dp).background(Color(0xFFFFF2B3), RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) {
                Icon(Icons.Default.CreditCard, null, tint = Ink)
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(date, fontWeight = FontWeight.SemiBold, color = Ink)
                Text(subtitle, color = Muted, fontSize = 12.sp)
            }
            Text(amount, fontWeight = FontWeight.Bold, color = Ink)
        }
    }
}
