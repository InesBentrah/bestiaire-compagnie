package bentrah.hamme.projet.data.room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface AnimauxDAO {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addNewAnimal(animal: Animaux) : Long

    @Query("SELECT * FROM Animaux")
    fun getAnimaux() : Flow<List<Animaux>>

    @Query("SELECT * FROM Animaux WHERE idAnimal = :id OR prenom = :prenom")
    fun getAnimal(prenom : String? = null, id : Int? = null) : Animaux?

    @Query("SELECT * FROM Animaux WHERE prenom = :prenom LIMIT 1")
    suspend fun getAnimalByPrenom(prenom: String): Animaux?

    @Update
    suspend fun updateAnimal(animal : Animaux)

    @Query("DELETE FROM Animaux WHERE idAnimal = :id")
    suspend fun suppAnimal(id : Int)

    @Query("SELECT espece FROM Bestiaire")
    suspend fun getAllEspeces() : List<String>

    @Query("DELETE FROM Animaux WHERE idAnimal > 0")
    suspend fun suppAllAnimaux()


}