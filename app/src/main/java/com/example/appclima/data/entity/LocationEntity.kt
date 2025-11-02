package com.example.appclima.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "saved_locations")
data class LocationEntity(
    @PrimaryKey
    val cityName: String,
    val temperature: Double,
    val description: String,
    val iconCode: String,
    val lastUpdated: Long = System.currentTimeMillis()
)