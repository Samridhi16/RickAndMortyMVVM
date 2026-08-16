package com.example.rickandmortymvvm.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.rickandmortymvvm.data.local.dao.CharacterDao
import com.example.rickandmortymvvm.data.local.entity.CharacterEntity

@Database(entities = [CharacterEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun characterDao(): CharacterDao
}