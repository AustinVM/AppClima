package com.example.appclima.ui

import androidx.compose.animation.*
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.appclima.data.entity.LocationEntity
import com.example.appclima.data.viewmodel.WeatherViewModel
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun WeatherScreen(viewModel: WeatherViewModel = viewModel()) {

    // Observamos el StateFlow del ViewModel. Compose se recompone
    // automáticamente cuando esta lista cambia.
    val locations by viewModel.locations.collectAsState()
    val keyboardController = LocalSoftwareKeyboardController.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mi Clima") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        floatingActionButton = {
            // Dejaremos el FAB solo como icono, usaremos la barra inferior.
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            // 1. Barra para agregar ubicación
            AddLocationInput(
                onAddLocation = { cityName ->
                    viewModel.addLocation(cityName)
                    keyboardController?.hide()
                }
            )

            // 2. Lista de ubicaciones guardadas
            LazyColumn(
                modifier = Modifier.weight(1f)
            ) {
                items(locations, key = { it.cityName }) { location ->
                    WeatherCard(
                        location = location,
                        onDelete = { viewModel.deleteLocation(location.cityName) },
                        modifier = Modifier.animateItem()
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddLocationInput(onAddLocation: (String) -> Unit) {
    var text by remember { mutableStateOf("") }
    val keyboardController = LocalSoftwareKeyboardController.current

    OutlinedTextField(
        value = text,
        onValueChange = { text = it },
        label = { Text("Agregar ciudad (ej. Bogotá)") },
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        singleLine = true,
        trailingIcon = {
            IconButton(onClick = {
                onAddLocation(text)
                text = ""
            }) {
                Icon(Icons.Default.Add, contentDescription = "Agregar")
            }
        },
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
        keyboardActions = KeyboardActions(onDone = {
            onAddLocation(text)
            text = ""
            keyboardController?.hide()
        })
    )
}

@Composable
fun WeatherCard(
    location: LocationEntity,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier
) {
    // URL del icono de OpenWeatherMap
    val iconUrl = "https://openweathermap.org/img/wn/${location.iconCode}@2x.png"

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Icono del clima
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(iconUrl)
                    .crossfade(true)
                    .build(),
                contentDescription = "Icono de ${location.description}",
                modifier = Modifier.size(60.dp)
            )

            Spacer(modifier = Modifier.width(16.dp))

            // Información (Ciudad, Temp, Desc)
            Column(modifier = Modifier.weight(1f)) {
                Text(location.cityName, style = MaterialTheme.typography.titleLarge)
                Text(location.description, style = MaterialTheme.typography.bodyMedium)
            }

            // Temperatura
            Text(
                "${location.temperature.roundToInt()}°C",
                style = MaterialTheme.typography.displaySmall,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            // Botón de borrar
            IconButton(onClick = onDelete) {
                Icon(
                    Icons.Default.Delete,
                    contentDescription = "Eliminar ${location.cityName}",
                    tint = Color.Red.copy(alpha = 0.7f)
                )
            }
        }
    }
}