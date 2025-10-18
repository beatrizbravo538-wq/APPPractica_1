package com.example.apppractica_1.Presentation.Screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.example.apppractica_1.Data.Model.Products // Asegúrate de que la ruta a tu data class sea correcta.
import java.text.DecimalFormat

// 1. Lista de ejemplo de productos para mostrar.
//    Utiliza el data class "Products" que creaste.
val sampleProducts = listOf(
    Products("Laptop Gamer Pro", 1500.50, "Laptop", "https://plazavea.vteximg.com.br/arquivos/categoria-laptop-core-i3.png"),
    Products("iPhone 15", 999.99, "Smartphone", "https://mac-center.com.pe/cdn/shop/files/IMG-18068224_m_jpeg_1.jpg?v=1757449936&width=823"),
    Products("Teclado Mecánico RGB", 120.00, "Accesorio", "https://upload.wikimedia.org/wikipedia/commons/5/5a/Computer_keyboard_ES_layout.svg"),
    Products("Monitor Curvo 4K", 750.80, "Accesorio", "https://www.impacto.com.pe/storage/products/sm/175832278267619.webp")
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatalogoProductosScreen(navController: NavController) {
    // 2. Calcula el precio total de los productos en la lista.
    val totalAmount = sampleProducts.sumOf { it.price }
    val decimalFormat = DecimalFormat("#.##")

    // 3. Scaffold proporciona una estructura de pantalla básica (barra superior, inferior, etc.).
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Catálogo de Productos") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                )
            )
        },
        bottomBar = {
            // La barra inferior muestra el precio total acumulado, como pide el examen.
            BottomAppBar {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Total Acumulado:", style = MaterialTheme.typography.titleMedium)
                    Text("S/ ${decimalFormat.format(totalAmount)}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                }
            }
        }
    ) { innerPadding ->
        // 4. LazyColumn crea una lista desplazable y eficiente, como pide el examen.
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding) // Aplica el padding del Scaffold.
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp) // Espacio entre cada tarjeta.
        ) {
            // Crea una tarjeta para cada producto en la lista.
            items(sampleProducts) { product ->
                ProductCard(product = product)
            }

            // Agrega el botón de regreso al final de la lista.
            item {
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = { navController.popBackStack() },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Regresar al Menú")
                }
            }
        }
    }
}

// 5. Composable separado para diseñar la tarjeta de un solo producto.
@Composable
fun ProductCard(product: Products) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp)) {
            // La imagen se carga desde una URL de internet usando la librería Coil.
            Image(
                painter = rememberAsyncImagePainter(product.imageUrl),
                contentDescription = product.name,
                modifier = Modifier.size(100.dp),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(product.name, style = MaterialTheme.typography.titleLarge)
                Text(product.category, style = MaterialTheme.typography.bodyMedium)
                Text("S/ ${product.price}", style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
            }
        }
    }
}
