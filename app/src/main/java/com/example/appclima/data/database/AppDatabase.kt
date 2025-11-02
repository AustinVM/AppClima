package com.example.appclima.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.appclima.data.entity.LocationEntity
import com.example.appclima.data.dao.LocationDao

@Database(entities = [LocationEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun locationDao(): LocationDao
}