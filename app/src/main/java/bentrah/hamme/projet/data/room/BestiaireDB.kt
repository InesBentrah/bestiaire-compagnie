package bentrah.hamme.projet.data.room

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Animaux::class, Bestiaire::class], version = 4)
abstract class BestiaireDB : RoomDatabase() {
    abstract fun bestiaireDAO(): BestiaireDAO

    companion object {
        @Volatile
        private var instance: BestiaireDB? = null

        fun getDB(context: Context): BestiaireDB {
            return instance ?: synchronized(this) {
                val newInstance = Room.databaseBuilder(
                    context.applicationContext,
                    BestiaireDB::class.java,
                    "Bestiaire"
                )
                    .fallbackToDestructiveMigration() // Utilisé uniquement pour le développement
                    .build()
                instance = newInstance
                newInstance
            }
        }
    }
}


