package com.example.appclima.data.api

// Modelos simplificados para la respuesta de OpenWeatherMap
data class WeatherApiResponse(
    val weather: List<WeatherDescription>,
    val main: MainStats,
    val name: String // Nombre de la ciudad
)

data class WeatherDescription(
    val description: String,
    val icon: String // Código del icono (ej. "01d")
)

data class MainStats(
    val temp: Double,
    val humidity: Int
)