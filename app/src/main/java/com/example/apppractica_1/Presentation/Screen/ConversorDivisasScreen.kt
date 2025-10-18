package com.example.apppractica_1.Presentation.Screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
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
import java.text.DecimalFormat

// Definimos las opciones  de conversión para evitar errores de tipeo
private const val USD_TO_PEN = "USD a PEN"
private const val PEN_TO_USD = "PEN a USD"

@Composable
fun ConversorDivisasScreen(navController: NavController) {
    // 1. Estados para guardar los datos del usuario
    var amount by remember { mutableStateOf("") }
    var conversionType by remember { mutableStateOf(USD_TO_PEN) }
    var resultMessage by remember { mutableStateOf("") }
    val conversionOptions = listOf(USD_TO_PEN, PEN_TO_USD)

    // 2. Diseño de la interfaz de usuario
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Conversor de Divisas", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(24.dp))

        // Caja de texto para que el usuario ingrese el monto
        OutlinedTextField(
            value = amount,
            onValueChange = { amount = it },
            label = { Text("Monto a convertir") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            singleLine = true
        )
        Spacer(modifier = Modifier.height(16.dp))

        // RadioButtons para seleccionar el tipo de conversión
        Column {
            conversionOptions.forEach { option ->
                Row(
                    Modifier
                        .fillMaxWidth()
                        .selectable(
                            selected = (option == conversionType),
                            onClick = { conversionType = option }
                        )
                        .padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = (option == conversionType),
                        onClick = null // El clic se maneja en la fila (Row)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = option)
                }
            }
        }
        Spacer(modifier = Modifier.height(24.dp))

        // Botón para calcular la conversión
        Button(onClick = {
            val amountDouble = amount.toDoubleOrNull()
            if (amountDouble != null) {
                val rate = 3.80 // Tasa de cambio fija
                val df = DecimalFormat("#.##") // Formato para dos decimales

                val conversionResult = if (conversionType == USD_TO_PEN) {
                    "Resultado: S/ ${df.format(amountDouble * rate)}"
                } else {
                    "Resultado: $ ${df.format(amountDouble / rate)}"
                }
                resultMessage = conversionResult
            } else {
                resultMessage = "Por favor, ingresa un monto válido."
            }
        }) {
            Text("Convertir")
        }
        Spacer(modifier = Modifier.height(24.dp))

        // Muestra el resultado
        if (resultMessage.isNotEmpty()) {
            Text(resultMessage, style = MaterialTheme.typography.headlineSmall)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Botón para volver al menú principal
        Button(onClick = { navController.popBackStack() }) {
            Text("Regresar al Menú")
        }
    }
}
