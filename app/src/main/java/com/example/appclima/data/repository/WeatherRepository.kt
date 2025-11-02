package com.example.appclima.data.repository

import com.example.appclima.data.api.WeatherApiService
import com.example.appclima.data.dao.LocationDao
import com.example.appclima.data.entity.LocationEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class WeatherRepository @Inject constructor(
    private val apiService: WeatherApiService,
    private val locationDao: LocationDao
) {

    // Expone el Flow de Room. La UI observará esto.
    val savedLocations: Flow<List<LocationEntity>> = locationDao.getAllLocations()

    suspend fun addNewLocation(cityName: String) {
        try {
            // 1. Obtener datos de la API
            val response = apiService.getCurrentWeather(cityName)

            // 2. Mapear la respuesta de la API a nuestra Entidad de Room
            val locationEntity = LocationEntity(
                cityName = response.name,
                temperature = response.main.temp,
                description = response.weather.firstOrNull()?.description ?: "N/A",
                iconCode = response.weather.firstOrNull()?.icon ?: ""
            )

            // 3. Guardar en la base de datos local
            locationDao.insertLocation(locationEntity)

        } catch (e: Exception) {
            // Manejar errores (ciudad no encontrada, sin internet, etc.)
            e.printStackTrace()
        }
    }

    /**
     * Elimina una ubicación de la base de datos.
     */
    suspend fun deleteLocation(cityName: String) {
        locationDao.deleteLocation(cityName)
    }
}