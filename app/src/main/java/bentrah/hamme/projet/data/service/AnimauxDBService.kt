package com.example.projetmobile.data.service

import android.app.Application
import android.graphics.Bitmap
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.projetmobile.data.room.Animaux
import com.example.projetmobile.data.room.AnimauxDB
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class AnimauxDBService(application: Application) : AndroidViewModel(application) {
    private val dao by lazy { AnimauxDB.getDB(application).animauxDAO() }
    var erreur = mutableStateOf(0)
    var animaux = mutableStateOf<List<Animaux>>(emptyList())
    var animalDetail = mutableStateOf<Animaux?>(null)

    // Ajouter un animal
    fun ajouterAnimal(e: String, n: String, p: Bitmap) {
        viewModelScope.launch(Dispatchers.IO) {
            if (-1L == dao.addNewAnimal(Animaux(espece = e, prenom = n, photo = p))) erreur.value = 1
            else erreur.value = 2
        }
    }

    // Mettre à jour un animal existant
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

    // Récupérer tous les animaux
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
