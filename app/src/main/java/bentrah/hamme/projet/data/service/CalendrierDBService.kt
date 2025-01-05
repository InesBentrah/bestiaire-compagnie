package bentrah.hamme.projet.data.service

import android.app.Application
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import bentrah.hamme.projet.data.room.Activite
import bentrah.hamme.projet.data.room.Calendrier
import bentrah.hamme.projet.data.room.CalendrierDB
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class CalendrierDBService(application: Application) : AndroidViewModel(application) {
    private val dao by lazy { CalendrierDB.getDB(application).calendrierDAO() }
    var erreur = mutableStateOf(0)
    var calendrier = dao.getCalendar()
    var activites = mutableStateOf<List<Activite>>(emptyList())
    var activiteDetail = mutableStateOf<Calendrier?>(null)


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

    fun updateActivite(event: Calendrier) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                dao.updateActivite(event)
                erreur.value = 2
            } catch (e: Exception) {
                erreur.value = 1
            }
        }
    }

    fun getActivite(id : Int) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val result = dao.getActivite(id)
                activiteDetail.value = result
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

    fun suppAllActivity(){
        viewModelScope.launch(Dispatchers.IO) {
            try {
                dao.suppAllActivity()
                erreur.value = 2
            } catch (e: Exception) {
                erreur.value = 1
            }

        }
    }
}



