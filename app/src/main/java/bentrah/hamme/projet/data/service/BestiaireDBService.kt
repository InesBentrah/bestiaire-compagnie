package bentrah.hamme.projet.data.service

import android.app.Application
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

    // Initialiser les données
    init {
        rafraichirEspeces()
    }
}
