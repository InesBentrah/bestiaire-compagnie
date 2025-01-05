package bentrah.hamme.projet.data.room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface CalendrierDAO {

    @Insert
    suspend fun addActivite(activity : Activite) : Long

    @Insert
    suspend fun addEvent(event : Calendrier)

    @Query("SELECT * FROM Calendrier")
    fun getAllCanlendar() : Flow<List<Calendrier>>

    @Query("SELECT * FROM Calendrier WHERE idEvent = :id")
    suspend fun getActivite(id : Int) : Calendrier?


    @Query("SELECT * FROM Calendrier WHERE animal = :prenom")
    fun  getCalendar(prenom : String): List<Calendrier>

    @Update
    suspend fun updateActivite(event : Calendrier)

    @Query("DELETE FROM Calendrier WHERE idEvent = :id")
    suspend fun suppActivite(id : Int)

    @Query("DELETE FROM Calendrier WHERE idEvent > 0")
    suspend fun suppAllActivity()

}