package bentrah.hamme.projet.data.room

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import bentrah.hamme.projet.data.room.Bestiaire

@Database(entities = [Animaux::class, Bestiaire::class], version = 10)
abstract class AnimauxDB : RoomDatabase() {
    abstract fun animauxDAO() : AnimauxDAO

    companion object {
        @Volatile
        private var instance : AnimauxDB? = null

        fun getDB(c : Context) : AnimauxDB {
            if(instance != null) return instance !!
            instance = Room.databaseBuilder(c.applicationContext, AnimauxDB::class.java, "Animaux").fallbackToDestructiveMigration().build()
            return instance !!
        }
    }
}

