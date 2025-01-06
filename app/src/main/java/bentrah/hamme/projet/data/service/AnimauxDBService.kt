package bentrah.hamme.projet.data.service

import android.app.Application
import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import bentrah.hamme.projet.R
import bentrah.hamme.projet.data.room.Animaux
import bentrah.hamme.projet.data.room.AnimauxDB
import bentrah.hamme.projet.data.room.Bestiaire
import bentrah.hamme.projet.data.room.BestiaireDB
import bentrah.hamme.projet.data.room.Calendrier
import bentrah.hamme.projet.data.room.CalendrierDB
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import java.io.File

class AnimauxDBService(application: Application) : AndroidViewModel(application) {
    private val dao by lazy { AnimauxDB.getDB(application).animauxDAO() }
    private val bestiaireDAO by lazy { BestiaireDB.getDB(application).bestiaireDAO() } // Ajout BestiaireDAO
    private val calendrierDAO by lazy { CalendrierDB.getDB(application).calendrierDAO() }
    var erreur = mutableStateOf(0)
    var animaux =  dao.getAnimaux()
    var especes = mutableStateOf<List<String>>(emptyList())
    var animalDetail = mutableStateOf<Animaux?>(null)

    // Ajouter un animal à la base de données
    fun ajouterAnimal(espece: String, prenom: String, photo: String?) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                // Récupérer toutes les espèces existantes
                val especesExistantes = bestiaireDAO.getAllEspeces().map { it.espece }
                val existingAnimal = dao.getAnimalByPrenom(prenom)
                // Vérifier si l'espèce existe
                if (especesExistantes.contains(espece) && existingAnimal == null) {
                    Log.d("Animaux", "Espèce trouvé : $espece")
                    val animal = Animaux(espece = espece, prenom = prenom, photo = photo)
                    dao.addNewAnimal(animal)
                    calendrierDAO.addEvent(Calendrier(0,"donner a manger","QUOTIDIEN","12:00",prenom))
                    if(espece=="Chien"){
                        calendrierDAO.addEvent(Calendrier(0,"promener","QUOTIDIEN","12:00",prenom))
                    }
                    Log.d("Animaux", "Animal ajouté : $animal")
                } else {
                    Log.e("Animaux", "Espèce $espece introuvable dans Bestiaire")
                }
            } catch (e: Exception) {
                Log.e("Animaux", "Erreur lors de l'ajout de l'animal", e)
            }
        }
    }

    // Mettre à jour un animal existant dans la base de données
    fun updateAnimal(animal: Animaux) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val oldAnimal = dao.getAnimal(null,animal.idAnimal)
                val calendrierEntries = oldAnimal?.let { calendrierDAO.getCalendar(it.prenom) }

                // Étape 2 : Mettre à jour le prénom dans le calendrier
                if (calendrierEntries != null) {
                    calendrierEntries.forEach { event ->
                        val updatedEvent = event.copy(animal = animal.prenom)
                        calendrierDAO.updateActivite(updatedEvent)
                    }
                }
                dao.updateAnimal(animal)
                erreur.value = 2
            } catch (e: Exception) {
                erreur.value = 1
            }
        }
    }


    // Renvoie la liste de toutes les especes presente dans la abse de données
    fun getEspeces(){
        viewModelScope.launch(Dispatchers.IO) {
            try{
                val resultat = dao.getAllEspeces()
                especes.value = resultat
                erreur.value = 2
            } catch (e: Exception) {
                erreur.value = 1
            }
        }
    }

    // Récupérer tous les animaux possèdés
    /*fun getAllAnimaux() {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val result = dao.getAnimaux()
                animaux.value = result
                erreur.value = 2
            } catch (e: Exception) {
                erreur.value = 1
            }
        }
    }*/

    // Récupérer un animal par prénom ou ID
    fun getAnimal(prenom: String?, id: Int?) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val result = dao.getAnimal(prenom, id)
                animalDetail.value = result
                erreur.value = 2
            } catch (e: Exception) {
                erreur.value = 1
            }
        }
    }
    // Supprimer un animal par ID
    fun supprimerAnimal(id: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                dao.suppAnimal(id)
                calendrierDAO.suppAllActivity()
                erreur.value = 2
            } catch (e: Exception) {
                erreur.value = 1
            }
        }
    }

    fun suppAllAnimaux() {
        viewModelScope.launch(Dispatchers.IO){
            try {
                dao.suppAllAnimaux()
                calendrierDAO.suppAllActivity()
                erreur.value = 2
            } catch (e : Exception){
                erreur.value = 1
            }
        }
    }

}
