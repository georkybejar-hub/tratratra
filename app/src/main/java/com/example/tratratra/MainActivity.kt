package com.example.tratratra

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.tratratra.ui.theme.TratratraTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ScaffoldExample()
        }
    }
}

// ---------------- CONTENEDORES ----------------

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScaffoldExample() {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Demo Componentes") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { }) {
                Text("+")
            }
        }
    ) { padding ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            color = MaterialTheme.colorScheme.background
        ) {
            // Contenido principal
            LazyColumnExample()
        }
    }
}

// LazyColumn mejorado con Cards
@Composable
fun LazyColumnExample() {
    val itemsList = listOf("Café", "Té", "Chocolate", "Jugo", "Agua")

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(16.dp)
    ) {
        items(itemsList) { item ->
            CardExample(item)
        }
    }
}

// ---------------- CONTROLES ----------------

// Card con botón e imagen
@Composable
fun CardExample(title: String = "Ejemplo") {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(text = title, style = MaterialTheme.typography.titleMedium)
                Text(text = "Descripción de $title", style = MaterialTheme.typography.bodySmall)
                Spacer(modifier = Modifier.height(8.dp))
                Button(onClick = { }) {
                    Text("Ver más")
                }
            }

            // Imagen por defecto (usa la del launcher)
            Image(
                painter = painterResource(id = R.drawable.ic_launcher_foreground),
                contentDescription = "Imagen $title",
                modifier = Modifier.size(60.dp)
            )
        }
    }
}

// TextField + Button
@Composable
fun InputExample() {
    var text by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("Escribe algo") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = { }) {
            Text("Enviar")
        }
    }
}

// Checkbox + Switch + Progress
@Composable
fun ControlsExample() {
    var checked by remember { mutableStateOf(false) }
    var switchOn by remember { mutableStateOf(false) }

    Column(modifier = Modifier.padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = checked, onCheckedChange = { checked = it })
            Text("Aceptar términos")
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Switch(checked = switchOn, onCheckedChange = { switchOn = it })
            Text("Notificaciones")
        }

        Spacer(modifier = Modifier.height(16.dp))
        CircularProgressIndicator()
    }
}

// Snackbar
@Composable
fun SnackbarExample() {
    Snackbar {
        Text("Este es un mensaje de ejemplo")
    }
}

// ---------------- PREVIEWS ----------------

@Preview(showBackground = true)
@Composable
fun PreviewAll() {
    Column {
        LazyColumnExample()
        InputExample()
        ControlsExample()
        SnackbarExample()
    }
}