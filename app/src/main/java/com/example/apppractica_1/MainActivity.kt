package com.example.apppractica_1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.apppractica_1.Presentation.navigation.AppNavGraph
import com.example.apppractica_1.ui.theme.Apppractica_1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Permite que la app use toda la pantalla para un look más moderno.
        enableEdgeToEdge()
        setContent {
            // Aplica el tema visual de tu app.
            Apppractica_1Theme {
                // Inicia el sistema de navegación, que mostrará la pantalla principal.
                AppNavGraph()
            }
        }
    }
}
