package bentrah.hamme.projet.data.room

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface AnimauxDAO {

    @Insert
    suspend fun addNewAnimal(animal: Animaux) : Long

    @Query("SELECT * FROM Animaux")
    fun getAnimaux() : Flow<List<Animaux>>

    @Query("SELECT * FROM Animaux WHERE idAnimal = :id OR prenom = :prenom")
    suspend fun getAnimal(prenom : String? = null, id : Int? = null) : Animaux?

    @Update
    suspend fun updateAnimal(animal : Animaux)

    @Query("DELETE FROM Animaux WHERE idAnimal = :id")
    suspend fun suppAnimal(id : Int)

    @Query("SELECT espece FROM Bestiaire")
    suspend fun getAllEspeces() : List<String>

    @Query("DELETE FROM Animaux WHERE idAnimal > 0")
    suspend fun suppAllAnimaux()

}