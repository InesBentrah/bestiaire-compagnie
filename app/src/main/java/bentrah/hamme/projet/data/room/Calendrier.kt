package com.example.projetmobile.data.room

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import kotlin.time.TimeMark

@Entity(
    foreignKeys = [
        ForeignKey(
            entity = Activite::class,
            parentColumns = ["titre"],
            childColumns = ["activite"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = Animaux::class,
            parentColumns = ["idAnimal"],
            childColumns = ["animal"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class Calendrier(
    @PrimaryKey (autoGenerate = true) val idEvent : Int = 0,
    val activite : String, // clé étranger de la table Activite
    val freq : String, // sera parmi ces trois choix [QUOTIDEN, HEBDOMADAIRE, UNIQUE]
    val time : TimeMark,
    val animal : Int // clé étranger de la table Animaux
)