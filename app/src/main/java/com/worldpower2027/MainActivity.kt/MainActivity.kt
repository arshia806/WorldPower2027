package com.worldpower2027

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class Country(
    val name: String,
    val economy: Int,
    val military: Int
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { WorldPowerGame() }
    }
}

@Composable
fun WorldPowerGame() {
    val countries = listOf(
        Country("ایران", 72, 78),
        Country("آمریکا", 100, 100),
        Country("چین", 96, 97),
        Country("روسیه", 82, 95),
        Country("آلمان", 88, 74),
        Country("فرانسه", 86, 82),
        Country("ترکیه", 76, 77),
        Country("هند", 84, 88),
        Country("ژاپن", 91, 79),
        Country("برزیل", 74, 70)
    )

    var selected by remember { mutableStateOf(countries[0]) }
    var day by remember { mutableIntStateOf(1) }
    var budget by remember { mutableIntStateOf(100) }
    var industry by remember { mutableIntStateOf(50) }

    MaterialTheme(colorScheme = darkColorScheme()) {
        Scaffold { padding ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Text(
                        "🌍 WORLD POWER 2027",
                        style = MaterialTheme.typography.headlineSmall
                    )
                    Text("شبیه‌ساز مدیریت و قدرت جهانی")
                }

                item {
                    Card {
                        Column(Modifier.padding(16.dp)) {
                            Text("روز بازی: $day")
                            Text("بودجه: $budget")
                            Button(onClick = {
                                day++
                                budget += 5
                            }) {
                                Text("روز بعد")
                            }
                        }
                    }
                }

                item {
                    Text(
                        "انتخاب کشور",
                        style = MaterialTheme.typography.titleLarge
                    )
                }

                items(countries) { country ->
                    OutlinedButton(
                        onClick = { selected = country },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            if (selected == country)
                                "✓ ${country.name}"
                            else country.name
                        )
                    }
                }

                item {
                    Card {
                        Column(
                            Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                "وضعیت ${selected.name}",
                                style = MaterialTheme.typography.titleLarge
                            )
                            Text("اقتصاد: ${selected.economy}/100")
                            Text("توان دفاعی: ${selected.military}/100")
                            Text("صنعت: $industry")

                            Slider(
                                value = industry.toFloat(),
                                onValueChange = {
                                    industry = it.toInt()
                                },
                                valueRange = 0f..100f
                            )

                            Button(onClick = {
                                if (budget >= 20) {
                                    budget -= 20
                                    industry = (industry + 10)
                                        .coerceAtMost(100)
                                }
                            }) {
                                Text("سرمایه‌گذاری صنعتی")
                            }
                        }
                    }
                }

                item {
                    Text(
                        "نسخه آزمایشی آفلاین؛ امکانات بیشتر در نسخه‌های بعدی اضافه می‌شوند."
                    )
                }
            }
        }
    }
}
