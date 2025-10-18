package com.example.apppractica_1.Presentation.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun HomeScreen(navController: NavController) {
    // Column organiza los botones verticalmente y los centra en la pantalla.
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Botón para la Calculadora de Edad Canina
        Button(onClick = { navController.navigate("dog_age_calculator") }) {
            Text("Calculadora de Edad Canina")
        }

        Spacer(modifier = Modifier.height(16.dp)) // Un espacio entre botones

        // Botón para el Conversor de Divisas
        Button(onClick = { navController.navigate("currency_converter") }) {
            Text("Conversor de Divisas")
        }

        Spacer(modifier = Modifier.height(16.dp)) // Un espacio entre botones

        // Botón para el Catálogo de Productos
        Button(onClick = { navController.navigate("product_catalog") }) {
            Text("Catálogo de Productos Tecnológicos")
        }
    }
}