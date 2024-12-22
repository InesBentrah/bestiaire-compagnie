package com.example.projetmobile.data.room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity (
    indices = [
        androidx.room.Index(value = ["titre"], unique = true)
    ]
)
data class Activite (
    @PrimaryKey (autoGenerate = true) val idActivite: Int = 0,
    val titre : String
)