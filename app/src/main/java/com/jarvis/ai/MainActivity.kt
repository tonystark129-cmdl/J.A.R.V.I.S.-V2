
package com.jarvis.ai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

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

    val infinite = rememberInfiniteTransition(label = "core")
    val rotation by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(9000, easing = LinearEasing)
        ),
        label = "rotation"
    )

    val pulse by infinite.animateFloat(
        initialValue = 0.88f,
        targetValue = 1.12f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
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

        Box(
            modifier = Modifier.size(270.dp),
            contentAlignment = Alignment.Center
        ) {
            Canvas(Modifier.fillMaxSize()) {
                val center = Offset(size.width / 2, size.height / 2)
                val radius = size.minDimension * 0.44f

                drawCircle(
                    Cyan.copy(alpha = 0.10f),
                    radius = radius * pulse,
                    center = center
                )

                drawCircle(
                    Cyan.copy(alpha = 0.8f),
                    radius = radius,
                    center = center,
                    style = Stroke(width = 2.dp.toPx())
                )

                drawCircle(
                    Cyan.copy(alpha = 0.45f),
                    radius = radius * 0.76f,
                    center = center,
                    style = Stroke(width = 1.dp.toPx())
                )

                drawArc(
                    color = Cyan,
                    startAngle = rotation,
                    sweepAngle = 75f,
                    useCenter = false,
                    topLeft = Offset(
                        center.x - radius * 0.85f,
                        center.y - radius * 0.85f
                    ),
                    size = androidx.compose.ui.geometry.Size(
                        radius * 1.7f,
                        radius * 1.7f
                    ),
                    style = Stroke(width = 5.dp.toPx())
                )

                drawCircle(
                    Cyan.copy(alpha = 0.85f),
                    radius = radius * 0.34f,
                    center = center,
                    style = Stroke(width = 3.dp.toPx())
                )

                for (i in 0 until 36) {
                    val angle = Math.toRadians(i * 10.0)
                    val inner = radius * 0.87f
                    val outer = radius * 0.95f

                    val start = Offset(
                        center.x + kotlin.math.cos(angle).toFloat() * inner,
                        center.y + kotlin.math.sin(angle).toFloat() * inner
                    )
                    val end = Offset(
                        center.x + kotlin.math.cos(angle).toFloat() * outer,
                        center.y + kotlin.math.sin(angle).toFloat() * outer
                    )

                    drawLine(
                        Cyan.copy(alpha = 0.7f),
                        start,
                        end,
                        strokeWidth = 2.dp.toPx()
                    )
                }
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    "J",
                    color = Color.White,
                    fontSize = 65.sp,
                    fontWeight = FontWeight.ExtraLight
                )
                Text(
                    "AI CORE",
                    color = Cyan,
                    fontSize = 10.sp,
                    letterSpacing = 3.sp
                )
            }
        }

        Spacer(Modifier.height(22.dp))

        Text(
            response,
            color = Cyan,
            fontSize = 13.sp,
            letterSpacing = 2.sp
        )

        Spacer(Modifier.height(25.dp))

        OutlinedTextField(
            value = command,
            onValueChange = { command = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text("Ask JARVIS anything...", color = Color.Gray)
            },
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = Cyan,
                unfocusedBorderColor = Cyan.copy(alpha = 0.4f),
                cursorColor = Cyan
            )
        )

        Spacer(Modifier.height(12.dp))

        Button(
            onClick = {
                response = if (command.isNotBlank()) {
                    "COMMAND RECEIVED: ${command.uppercase()}"
                } else {
                    "AWAITING COMMAND"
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

        Spacer(Modifier.height(25.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            StatusItem("AI CORE", "ONLINE")
            StatusItem("VOICE", "READY")
            StatusItem("NETWORK", "READY")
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

@Composable
fun StatusItem(title: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(title, color = Color.Gray, fontSize = 9.sp)
        Spacer(Modifier.height(5.dp))
        Text(
            value,
            color = Cyan,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold
        )
    }
}
