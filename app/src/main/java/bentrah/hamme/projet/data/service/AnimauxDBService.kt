package bentrah.hamme.projet.data.service

import android.app.Application
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import bentrah.hamme.projet.data.room.Animaux
import bentrah.hamme.projet.data.room.AnimauxDB
import bentrah.hamme.projet.data.room.Bestiaire
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class AnimauxDBService(application: Application) : AndroidViewModel(application) {
    private val dao by lazy { AnimauxDB.getDB(application).animauxDAO() }
    var erreur = mutableStateOf(0)
    var animaux = mutableStateOf<List<Animaux>>(emptyList())
    var especes = mutableStateOf<List<String>>(emptyList())
    var animalDetail = mutableStateOf<Animaux?>(null)

    // Ajouter un animal à la base de données
    fun ajouterAnimal(e: String, n: String, f: String) {
        viewModelScope.launch(Dispatchers.IO) {
            if (-1L == dao.addNewAnimal(Animaux(espece = e, prenom = n, photo = f))) erreur.value = 1
            else erreur.value = 2
        }
    }

    // Mettre à jour un animal existant dans la base de données
    fun updateAnimal(animal: Animaux) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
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
    fun getAllAnimaux() {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val result = dao.getAnimaux()
                animaux.value = result
                erreur.value = 2
            } catch (e: Exception) {
                erreur.value = 1
            }
        }
    }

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
                erreur.value = 2
            } catch (e: Exception) {
                erreur.value = 1
            }
        }
    }
}
