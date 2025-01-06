package bentrah.hamme.projet.data.room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity (
    tableName = "Activite",
    indices = [
        androidx.room.Index(value = ["titre"], unique = true)
    ]
)
data class Activite (
    @PrimaryKey (autoGenerate = true) val idActivite: Int = 0,
    val titre : String
)
{

    constructor() : this(-1, "")
}