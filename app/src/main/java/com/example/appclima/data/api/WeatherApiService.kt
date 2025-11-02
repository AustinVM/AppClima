package com.example.appclima.data.api

import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApiService {
    // Nota: ¡Nunca expongas tu API Key así en producción!
    // Guárdala en build.gradle o un archivo local. La clave se encuentra en este archivo netamente para fines didácticos.
    companion object {
        const val API_KEY = "fea2b2ed2b0aee0f6354afd001a2398c"
    }

    @GET("data/2.5/weather")
    suspend fun getCurrentWeather(
        @Query("q") cityName: String,
        @Query("appid") apiKey: String = API_KEY,
        @Query("units") units: String = "metric", // Para grados Celsius
        @Query("lang") lang: String = "es" // Para español
    ): WeatherApiResponse // DTO de respuesta
}