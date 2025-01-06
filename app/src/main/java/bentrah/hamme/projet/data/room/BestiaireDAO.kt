package bentrah.hamme.projet.data.room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface BestiaireDAO {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addEspece(espece: Bestiaire)

    @Query("SELECT * FROM Bestiaire")
    suspend fun getAllEspeces(): List<Bestiaire>
}
