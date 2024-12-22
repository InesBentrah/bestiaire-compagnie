package com.example.projetmobile.data.room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface CalendrierDAO {

    @Insert
    suspend fun addActivite(activity : Activite) : Long

    @Insert
    suspend fun addEvent(event : Calendrier)

    @Query("SELECT * FROM Calendrier WHERE animal = :idAnimal")
    suspend fun getCalendar(idAnimal : Int)

    @Update
    suspend fun updateActivite(event : Calendrier)

    @Query("DELETE FROM Calendrier WHERE idEvent = :id")
    suspend fun suppActivite(id : Int)

}