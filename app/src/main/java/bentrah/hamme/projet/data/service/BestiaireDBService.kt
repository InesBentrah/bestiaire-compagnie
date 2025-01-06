package bentrah.hamme.projet.data.service

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import bentrah.hamme.projet.data.room.Bestiaire
import bentrah.hamme.projet.data.room.BestiaireDAO
import bentrah.hamme.projet.data.room.BestiaireDB
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class BestiaireDBService(application: Application) : AndroidViewModel(application) {
    private val dao by lazy { BestiaireDB.getDB(application).bestiaireDAO() }

    // Stocke les espèces
    private val _especes = MutableStateFlow<List<Bestiaire>>(emptyList())
    val especes = _especes.asStateFlow()

    init {
        loadEspeces()
    }

    private fun loadEspeces() {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val especesExistantes = dao.getAllEspeces()
                _especes.value = especesExistantes
                Log.d("Bestiaire", "Espèce trouvée : $especesExistantes")
            } catch (e: Exception) {
                Log.e("loadEspeces", "Erreur lors de la récupération des espèces", e)
            }
        }
    }
    // Ajouter une espèce
    fun ajouterEspece(espece: String) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                dao.addEspece(Bestiaire(espece = espece))
                rafraichirEspeces()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
    fun getEspeces(): List<Bestiaire> {
        var especesList = emptyList<Bestiaire>()
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val especesExistantes = dao.getAllEspeces()
                especesList = especesExistantes
                Log.d("Bestiaire", "Espèce trouvé : $especesExistantes")

            } catch (e: Exception) {
                Log.e("getEspeces", "Erreur lors de la récupération des espèces", e)
            }
        }
        return especesList
    }

    // Récupérer toutes les espèces
    private fun rafraichirEspeces() {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val result = dao.getAllEspeces()
                _especes.value = result
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
    fun verifierEtAjouterEspece(espece: String) {
        viewModelScope.launch(Dispatchers.IO) {
            val especesExistantes = dao.getAllEspeces().map { it.espece }
            if (!especesExistantes.contains(espece)) {
                dao.addEspece(Bestiaire(espece = espece))
                Log.d("Bestiaire", "Espèce ajoutée : $espece")
            } else {
                Log.d("Bestiaire", "Espèce déjà existante : $espece")
            }
        }
    }

    // Initialiser les données
    init {
        rafraichirEspeces()
    }
}
