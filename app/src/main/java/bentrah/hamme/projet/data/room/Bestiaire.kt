package com.example.projetmobile.data.room

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(indices = [ Index(value = ["espece"], unique = true )])
data class Bestiaire (
    @PrimaryKey (autoGenerate = true) val idEspece : Int = 0,
    val espece : String // on ne veut pas avoir deux occurences de "chien" dnas notre bestiaire, donc unique
)