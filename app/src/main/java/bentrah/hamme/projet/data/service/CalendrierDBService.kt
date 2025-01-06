package bentrah.hamme.projet.data.service

import android.app.Application
import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import bentrah.hamme.projet.data.room.Activite
import bentrah.hamme.projet.data.room.Animaux
import bentrah.hamme.projet.data.room.AnimauxDB
import bentrah.hamme.projet.data.room.BestiaireDB
import bentrah.hamme.projet.data.room.Calendrier
import bentrah.hamme.projet.data.room.CalendrierDB
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlin.time.TimeMark


class CalendrierDBService(application: Application) : AndroidViewModel(application) {
    private val dao by lazy { CalendrierDB.getDB(application).calendrierDAO() }
    var erreur = mutableStateOf(0)
    var calendrier = dao.getAllCanlendar()
    private val animaldao by lazy { AnimauxDB.getDB(application).animauxDAO() }
    val calendrierAnimal = MutableStateFlow<List<Calendrier>>(emptyList())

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
                val exist= animaldao.getAnimalByPrenom(animal);
                if(exist!=null){
                    val event = Calendrier(
                        idEvent = 0, // Auto-généré
                        activite = a,
                        freq = f,
                        time = t,
                        animal = exist.prenom
                    )
                    dao.addEvent(event)
                    erreur.value = 2
                }
            } catch (e: Exception) {
                Log.e("CalendrierDBService", "Erreur lors de l'ajout de l'activité", e)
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


    // Récupérer les événements pour un animal
    fun getCalendar(prenom:String) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val result = dao.getCalendar(prenom)
                calendrierAnimal.value = result
            } catch (e: Exception) {
                erreur.value = 1
                Log.e("CalendrierDBService", "Erreur lors du chargement du calendrier de l'animal $prenom: ${e.message}")
            }
        }
    }

    // Supprimer un événement
    fun supprimerEvenement(id: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                dao.suppActivite(id)
                calendrier = dao.getAllCanlendar()
                val currentPrenom = calendrierAnimal.value.firstOrNull()?.animal
                if (currentPrenom != null) {
                    calendrierAnimal.value = dao.getCalendar(currentPrenom)
                }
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
