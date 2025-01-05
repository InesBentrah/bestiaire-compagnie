package bentrah.hamme.projet.data.room

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import kotlin.time.TimeMark

@Entity(
    tableName = "Calendrier",
    indices = [
        androidx.room.Index(value = ["activite"]), // Index pour activite
        androidx.room.Index(value = ["animal"]) // Index pour animal
    ]
)
data class Calendrier(
    @PrimaryKey (autoGenerate = true) val idEvent : Int = 0,
    val activite : String, // clé étranger de la table Activite
    val freq : String, // sera parmi ces trois choix [QUOTIDEN, HEBDOMADAIRE, UNIQUE]
    val time : String,
    val animal :  String
)