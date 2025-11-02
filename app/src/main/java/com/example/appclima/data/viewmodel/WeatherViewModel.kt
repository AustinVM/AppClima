package com.example.appclima.data.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.appclima.data.entity.LocationEntity
import com.example.appclima.data.repository.WeatherRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WeatherViewModel @Inject constructor(
    private val repository: WeatherRepository
) : ViewModel() {

    // Expone la lista de ubicaciones guardadas como un StateFlow
    // (un flujo de datos que mantiene el último estado).
    val locations: StateFlow<List<LocationEntity>> = repository.savedLocations
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000), // Se mantiene activo 5s
            initialValue = emptyList() // Valor inicial mientras carga
        )

    // Podrías agregar otros estados, como isLoading, errorMessages, etc.
    // val uiState = ...

    /**
     * Llama al repositorio para agregar una nueva ciudad.
     */
    fun addLocation(cityName: String) {
        if (cityName.isBlank()) return
        viewModelScope.launch {
            repository.addNewLocation(cityName)
        }
    }

    /**
     * Llama al repositorio para eliminar una ciudad.
     */
    fun deleteLocation(cityName: String) {
        viewModelScope.launch {
            repository.deleteLocation(cityName)
        }
    }
}