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

)
data class Animaux(
    @PrimaryKey (autoGenerate = true) val idAnimal : Int = 0,
    val espece : String,
    val prenom : String,
    val photo : String?
){
    constructor() : this(-1,"", "", "")
}
