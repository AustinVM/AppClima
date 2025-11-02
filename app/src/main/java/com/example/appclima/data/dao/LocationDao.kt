package com.example.appclima.data.dao

import androidx.room.*
import com.example.appclima.data.entity.LocationEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface LocationDao {

    // Usamos Flow para que la UI se actualice automáticamente
    // cuando cambien los datos.
    @Query("SELECT * FROM saved_locations ORDER BY cityName ASC")
    fun getAllLocations(): Flow<List<LocationEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLocation(location: LocationEntity)

    @Query("DELETE FROM saved_locations WHERE cityName = :cityName")
    suspend fun deleteLocation(cityName: String)
}