package com.example.apppractica_1.Presentation.Screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalculadoraEdadCaninaScreen(navController: NavController) {
    // 1. Estados para guardar los datos que el usuario ingresa
    var dogAge by remember { mutableStateOf("") }
    var isDropdownExpanded by remember { mutableStateOf(false) }
    var selectedSize by remember { mutableStateOf("Pequeño") }
    var calculatedAgeMessage by remember { mutableStateOf("") }
    val dogSizes = listOf("Pequeño", "Mediano", "Grande")

    // 2. Diseño de la interfaz de usuario
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Calculadora de Edad Canina", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(24.dp))

        // Caja de texto para que el usuario ingrese la edad
        OutlinedTextField(
            value = dogAge,
            onValueChange = { dogAge = it },
            label = { Text("Edad de tu perro (años humanos)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true
        )
        Spacer(modifier = Modifier.height(16.dp))

        // Menú desplegable para seleccionar el tamaño del perro
        ExposedDropdownMenuBox(
            expanded = isDropdownExpanded,
            onExpandedChange = { isDropdownExpanded = !isDropdownExpanded }
        ) {
            OutlinedTextField(
                value = selectedSize,
                onValueChange = {},
                readOnly = true,
                label = { Text("Tamaño del perro") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = isDropdownExpanded) },
                modifier = Modifier.menuAnchor()
            )
            ExposedDropdownMenu(
                expanded = isDropdownExpanded,
                onDismissRequest = { isDropdownExpanded = false }
            ) {
                dogSizes.forEach { size ->
                    DropdownMenuItem(
                        text = { Text(size) },
                        onClick = {
                            selectedSize = size
                            isDropdownExpanded = false
                        }
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(24.dp))

        // Botón para ejecutar el cálculo
        Button(onClick = {
            val ageInt = dogAge.toIntOrNull()
            // Valida que la edad sea un número positivo
            if (ageInt != null && ageInt > 0) {
                val result = when (selectedSize) {
                    "Pequeño" -> ageInt * 5
                    "Mediano" -> ageInt * 6
                    "Grande" -> ageInt * 7
                    else -> 0
                }
                // Muestra el resultado con un mensaje divertido
                calculatedAgeMessage = "¡Tu perro tiene $result años perrunos! 🐾"
            } else {
                calculatedAgeMessage = "Por favor, ingresa una edad válida."
            }
        }) {
            Text("Calcular Edad")
        }
        Spacer(modifier = Modifier.height(24.dp))

        // Muestra el resultado del cálculo
        if (calculatedAgeMessage.isNotEmpty()) {
            Text(calculatedAgeMessage, style = MaterialTheme.typography.titleLarge)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Botón para volver al menú principal
        Button(onClick = { navController.popBackStack() }) {
            Text("Regresar al Menú")
        }
    }
}
