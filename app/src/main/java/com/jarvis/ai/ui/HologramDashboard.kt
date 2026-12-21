
package com.jarvis.ai.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Cyan = Color(0xFF00E5FF)
private val Panel = Color(0xFF071C2C)

@Composable
fun HologramDashboard(
    city: String,
    onClose: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF020914))
            .padding(18.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    "GLOBAL INTELLIGENCE",
                    color = Cyan,
                    fontSize = 10.sp,
                    letterSpacing = 2.sp
                )
                Text(
                    city.uppercase(),
                    color = Color.White,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            TextButton(onClick = onClose) {
                Text("CLOSE X", color = Cyan)
            }
        }

        Spacer(Modifier.height(18.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                HologramPanel("GLOBAL MAP", "OPENSTREETMAP") {
                    GlobalMap(
                        city = city,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(250.dp)
                    )
                }
            }

            item {
                HologramPanel("LIVE NEWS", "NEWS MODULE") {
                    Text(
                        "Latest news for $city will appear here.",
                        color = Color.White
                    )
                }
            }

            item {
                HologramPanel("LIVE WEATHER", "WEATHER MODULE") {
                    Text(
                        "Weather information for $city.",
                        color = Color.White
                    )
                }
            }

            item {
                HologramPanel("CITY INTELLIGENCE", "DATA MODULE") {
                    Text(
                        "City information, landmarks and population for $city.",
                        color = Color.White
                    )
                }
            }
        }
    }
}

@Composable
fun HologramPanel(
    title: String,
    status: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Panel, RoundedCornerShape(16.dp))
            .padding(16.dp)
    ) {
        Text(
            title,
            color = Cyan,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 2.sp
        )
        Spacer(Modifier.height(5.dp))
        Text(status, color = Color.Gray, fontSize = 9.sp)
        Spacer(Modifier.height(14.dp))
        content()
    }
}
