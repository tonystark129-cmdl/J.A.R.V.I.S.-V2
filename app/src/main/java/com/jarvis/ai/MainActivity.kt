
package com.jarvis.ai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jarvis.ai.ui.HologramDashboard

private val Cyan = Color(0xFF00E5FF)
private val Background = Color(0xFF020914)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = android.graphics.Color.rgb(2, 9, 20)
        window.navigationBarColor = android.graphics.Color.rgb(2, 9, 20)

        setContent {
            MaterialTheme {
                JarvisScreen()
            }
        }
    }
}

@Composable
fun JarvisScreen() {
    var command by remember { mutableStateOf("") }
    var response by remember { mutableStateOf("SYSTEM ONLINE") }
    var selectedCity by remember { mutableStateOf<String?>(null) }

    if (selectedCity != null) {
        HologramDashboard(
            city = selectedCity!!,
            onClose = { selectedCity = null }
        )
        return
    }

    val infinite = rememberInfiniteTransition(label = "core")
    val rotation by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(9000, easing = LinearEasing)
        ),
        label = "rotation"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(18.dp))

        Text(
            "J.A.R.V.I.S.",
            color = Cyan,
            fontSize = 29.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 5.sp
        )

        Text(
            "PERSONAL AI SYSTEM",
            color = Color.LightGray,
            fontSize = 10.sp,
            letterSpacing = 3.sp
        )

        Spacer(Modifier.height(34.dp))

        Canvas(
            modifier = Modifier.size(270.dp)
        ) {
            val center = androidx.compose.ui.geometry.Offset(
                size.width / 2,
                size.height / 2
            )
            val radius = size.minDimension * 0.42f

            drawCircle(
                Cyan.copy(alpha = 0.12f),
                radius = radius,
                center = center
            )

            drawCircle(
                Cyan,
                radius = radius,
                center = center,
                style = Stroke(width = 3.dp.toPx())
            )

            drawArc(
                Cyan,
                rotation,
                90f,
                false,
                style = Stroke(width = 6.dp.toPx())
            )

            drawCircle(
                Cyan.copy(alpha = 0.7f),
                radius = radius * 0.45f,
                center = center,
                style = Stroke(width = 3.dp.toPx())
            )
        }

        Spacer(Modifier.height(22.dp))

        Text(response, color = Cyan, fontSize = 13.sp)

        Spacer(Modifier.height(25.dp))

        OutlinedTextField(
            value = command,
            onValueChange = { command = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text("Ask JARVIS anything...", color = Color.Gray)
            },
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = Cyan,
                unfocusedBorderColor = Cyan.copy(alpha = 0.4f)
            )
        )

        Spacer(Modifier.height(12.dp))

        Button(
            onClick = {
                val text = command.trim()
                val match = Regex(
                    """(?i)(?:show me|open|analyze)\s+(.+)"""
                ).find(text)

                if (match != null) {
                    selectedCity = match.groupValues[1]
                        .trim()
                        .removeSuffix(".")
                    response = "HOLOGRAM ACTIVATED"
                } else {
                    response = "COMMAND RECEIVED"
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF063B55)
            ),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text(
                "EXECUTE COMMAND",
                color = Cyan,
                letterSpacing = 2.sp
            )
        }

        Spacer(Modifier.weight(1f))

        Text(
            "STARK INDUSTRIES • JARVIS V2",
            color = Color.Gray,
            fontSize = 9.sp,
            letterSpacing = 2.sp
        )
    }
}
