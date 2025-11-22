package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme
import kotlin.math.roundToInt

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApplicationTheme {
                SimpleIotApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SimpleIotApp() {

    // -----------------------------
    // ESTADOS (Todo aquí)
    // -----------------------------
    var autoMode by remember { mutableStateOf(true) }
    var isLedOn by remember { mutableStateOf(false) }
    var threshold by remember { mutableFloatStateOf(400f) }      // <-- CORREGIDO
    var currentLux by remember { mutableFloatStateOf(350f) }     // <-- CORREGIDO
    var ledColor by remember { mutableStateOf(Color(0xFF2EA3FF)) }

    // -----------------------------
    // LÓGICA AUTOMÁTICA
    // -----------------------------
    if (autoMode) {
        isLedOn = currentLux < threshold
    }

    // -----------------------------
    // UI COMPLETA
    // -----------------------------
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Control de Luminosidad") }
            )
        }
    ) { pad ->

        Column(
            Modifier
                .padding(pad)
                .fillMaxSize()
                .background(Color(0xFF071019)),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(Modifier.height(15.dp))

            // SENSOR LUX
            Box(
                Modifier
                    .padding(10.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color(0xFF0F1720))
                    .padding(20.dp)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {

                    Text(
                        "Sensor de Luz",
                        color = Color.White,
                        fontSize = 18.sp
                    )

                    Text(
                        "${currentLux.roundToInt()} lux",
                        color = Color(0xFF2EA3FF),
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold
                    )

                    // Slider para simular luz
                    Slider(
                        value = currentLux,
                        onValueChange = { currentLux = it },
                        valueRange = 0f..1000f
                    )
                }
            }

            Spacer(Modifier.height(15.dp))

            // BOTONES
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {

                // BOTÓN AUTO
                Column(
                    Modifier
                        .clip(RoundedCornerShape(15.dp))
                        .background(Color(0xFF0F1720))
                        .clickable { autoMode = true }
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Auto", color = Color.White)
                }

                // BOTÓN MANUAL
                Column(
                    Modifier
                        .clip(RoundedCornerShape(15.dp))
                        .background(Color(0xFF0F1720))
                        .clickable {
                            autoMode = false
                            isLedOn = !isLedOn
                        }
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Manual", color = Color.White)
                }

                // BOTÓN CAMBIAR COLOR
                Column(
                    Modifier
                        .clip(RoundedCornerShape(15.dp))
                        .background(Color(0xFF0F1720))
                        .clickable {
                            ledColor =
                                if (ledColor == Color.Red) Color.Green else if (ledColor == Color.Green) Color.Blue else Color.Red
                        }
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Color", color = Color.White)
                }
            }

            Spacer(Modifier.height(25.dp))

            // UMBRAL
            Text(
                "Umbral: ${threshold.roundToInt()}",
                color = Color.White,
                fontSize = 20.sp
            )

            Slider(
                value = threshold,
                onValueChange = { threshold = it },
                valueRange = 0f..1000f
            )

            Spacer(Modifier.height(25.dp))

            // LED
            Box(
                Modifier
                    .size(150.dp)
                    .clip(CircleShape)
                    .background(if (isLedOn) ledColor else Color.DarkGray)
            )

            Spacer(Modifier.height(10.dp))

            Text(
                if (isLedOn) "Luz Encendida" else "Luz Apagada",
                color = Color.White,
                fontSize = 18.sp
            )
        }
    }
}