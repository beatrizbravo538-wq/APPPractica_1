package com.example.apppractica_1.Presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.apppractica_1.Presentation.home.HomeScreen

import com.example.apppractica_1.Presentation.Screen.ConversorDivisasScreen
import com.example.apppractica_1.Presentation.Screen.CatalogoProductosScreen
import com.example.apppractica_1.Presentation.Screen.CalculadoraEdadCaninaScreen

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "home") {
        composable("home") { HomeScreen(navController) }
        composable("dog_age_calculator") { CalculadoraEdadCaninaScreen(navController) }
        composable("currency_converter") { ConversorDivisasScreen(navController) }
        composable("product_catalog") { CatalogoProductosScreen(navController) }
    }
}
