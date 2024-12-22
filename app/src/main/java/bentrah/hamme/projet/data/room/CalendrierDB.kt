package com.example.projetmobile.data.room

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Activite::class, Calendrier::class], version = 5)
abstract class CalendrierDB : RoomDatabase() {
    abstract fun calendrierDAO() : CalendrierDAO

    companion object {
        @Volatile
        private var instance :CalendrierDB? = null

        fun getDB(c : Context) : CalendrierDB {
            if(instance != null) return instance !!
            instance = Room.databaseBuilder(c.applicationContext, CalendrierDB::class.java, "Calendrier").fallbackToDestructiveMigration().build()
            return instance !!
        }
    }
}