package bentrah.hamme.projet.data.service

import android.app.Application
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import bentrah.hamme.projet.data.room.Activite
import bentrah.hamme.projet.data.room.Calendrier
import bentrah.hamme.projet.data.room.CalendrierDB
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlin.time.TimeMark

class CalendrierDBService(application: Application) : AndroidViewModel(application) {
    private val dao by lazy { CalendrierDB.getDB(application).calendrierDAO() }
    var erreur = mutableStateOf(0)
    var calendrier = dao.getAllCanlendar()

    // Ajouter une nouvelle activité dans la abse de données
    fun ajouterActivite(t: String) {
        viewModelScope.launch(Dispatchers.IO) {
            if (-1L == dao.addActivite(Activite(titre = t))) erreur.value = 1
            else erreur.value = 2
        }
    }

    // Ajouter un événement
    fun ajouterEvenement(a: String, f: String, t: String, animal: String) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val event = Calendrier(
                    activite = a,
                    freq = f,
                    time = t,
                    animal = animal
                )
                dao.addEvent(event)
                erreur.value = 2
            } catch (e: Exception) {
                erreur.value = 1
            }
        }
    }

    // Récupérer les événements pour un animal
    fun getCalendarForAnimal(idAnimal: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val result = dao.getCalendar(idAnimal)
                calendrier = result
                erreur.value = 2
            } catch (e: Exception) {
                erreur.value = 1
            }
        }
    }

    // Supprimer un événement
    fun supprimerEvenement(id: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                dao.suppActivite(id)
                erreur.value = 2
            } catch (e: Exception) {
                erreur.value = 1
            }
        }
    }
}
