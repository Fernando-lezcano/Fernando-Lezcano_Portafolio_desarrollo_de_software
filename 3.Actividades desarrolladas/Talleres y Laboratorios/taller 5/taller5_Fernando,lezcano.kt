package com.example.taller5fernandolezcano

import android.os.Bundle
import android.os.SystemClock
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            JuegoAdivinar()
        }
    }
}

@Composable
fun JuegoAdivinar() {

    var numeroSecreto by remember { mutableStateOf((1..100).random()) }
    var texto by remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf("Adivina el número (1 - 100)") }
    var intentos by remember { mutableStateOf(0) }
    val maxIntentos = 3

    var juegoTerminado by remember { mutableStateOf(false) }

    // 🔧 CORREGIDO: ahora es mutable
    var tiempoInicio by remember { mutableStateOf(SystemClock.elapsedRealtime()) }
    var tiempoActual by remember { mutableStateOf(0L) }

    // ⏱ Cronómetro en vivo
    LaunchedEffect(tiempoInicio, juegoTerminado) {
        while (!juegoTerminado) {
            tiempoActual = (SystemClock.elapsedRealtime() - tiempoInicio) / 1000
            delay(1000)
        }
    }

    Column(modifier = Modifier.padding(20.dp)) {

        Text(text = "Tiempo: $tiempoActual segundos")

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = texto,
            onValueChange = {
                texto = it.filter { c -> c.isDigit() } // solo números
            },
            label = { Text("Ingresa un número") },
            enabled = !juegoTerminado
        )

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = {

                if (texto.isEmpty()) {
                    mensaje = "Ingresa un número válido"
                    return@Button
                }

                val numeroUsuario = texto.toInt()
                intentos++

                if (numeroUsuario == numeroSecreto) {
                    mensaje = "¡Correcto! Tiempo: $tiempoActual s"
                    juegoTerminado = true
                } else {
                    mensaje = if (numeroUsuario < numeroSecreto)
                        "El número es MAYOR"
                    else
                        "El número es MENOR"

                    if (intentos >= maxIntentos) {
                        mensaje = "Perdiste. El número era $numeroSecreto"
                        juegoTerminado = true
                    }
                }

                texto = ""

            },
            enabled = !juegoTerminado
        ) {
            Text("Validar")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(text = "Intentos: $intentos / $maxIntentos")

        Spacer(modifier = Modifier.height(10.dp))

        Text(text = mensaje)

        Spacer(modifier = Modifier.height(20.dp))

        //  Botón reiniciar
        if (juegoTerminado) {
            Button(onClick = {
                numeroSecreto = (1..100).random()
                texto = ""
                mensaje = "Adivina el número (1 - 100)"
                intentos = 0
                juegoTerminado = false

                // CLAVE: reinicia el tiempo correctamente
                tiempoInicio = SystemClock.elapsedRealtime()
                tiempoActual = 0
            }) {
                Text("Reiniciar")
            }
        }
    }
}