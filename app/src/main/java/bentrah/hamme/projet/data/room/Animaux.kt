package bentrah.hamme.projet.data.room

import android.graphics.Bitmap
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey
import bentrah.hamme.projet.data.room.Bestiaire

@Entity(
    indices = [
        androidx.room.Index(value = ["prenom"], unique = true)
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
    val photo : String?
)
