package bentrah.hamme.projet.data.room

import android.graphics.Bitmap
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey
import androidx.room.Index
import bentrah.hamme.projet.data.room.Bestiaire

@Entity(
    tableName = "Animaux",
    indices = [
        Index(value = ["prenom"], unique = true), // Index unique pour "prenom"
        Index(value = ["espece"]) // Index pour "espece" en tant que clé étrangère
    ],
    foreignKeys = [
        ForeignKey(
            entity = Bestiaire::class,
            parentColumns = ["espece"],
            childColumns = ["espece"],
            onDelete = ForeignKey.CASCADE // Même s'il y a peut de chance qu'on supprime une espèce du bestiaire
        )
    ]
)
data class Animaux(
    @PrimaryKey (autoGenerate = true) val idAnimal : Int = 0,
    val espece : String,
    val prenom : String,
    val photo : String? = null
){
    constructor() : this(-1,"", "")
}
