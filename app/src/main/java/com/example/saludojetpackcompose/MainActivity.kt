package com.example.saludojetpackcompose

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.saludojetpackcompose.ui.theme.SaludoJetpackComposeTheme

// Activity principal
class MainActivity : ComponentActivity() {

    // Evita warning por el padding del Scaffold
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Permite dibujar la UI de borde a borde
        enableEdgeToEdge()

        // Define el contenido Compose de la app
        setContent {
            SaludoJetpackComposeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) {
                    PantallaSaludo()
                }
            }
        }
    }
}

// Composable que representa la pantalla principal
@Composable
fun PantallaSaludo() {

    // Estados para el nombre introducido y el saludo mostrado
    var nombre by remember { mutableStateOf("") }
    var saludo by remember { mutableStateOf("") }

    // Layout en columna, centrado en pantalla
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        // Campo de texto para introducir el nombre
        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Botón que genera el saludo
        Button(
            onClick = {
                val nombreSinEspacio = nombre.trim()
                saludo = if (nombreSinEspacio.isEmpty())
                    "¡Hola!"
                else
                    "¡Hola, $nombreSinEspacio!"
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("SALUDAR")
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Botón que limpia el campo y el saludo
        OutlinedButton(
            onClick = {
                nombre = ""
                saludo = ""
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("BORRAR")
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Texto que muestra el saludo final
        Text(
            text = saludo,
            style = MaterialTheme.typography.titleMedium.copy(
                fontSize = 70.sp,
                lineHeight = 72.sp
            ),
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
    }
}
