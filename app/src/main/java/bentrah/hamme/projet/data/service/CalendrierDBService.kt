package com.example.projetmobile.data.service

import android.app.Application
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.projetmobile.data.room.Activite
import com.example.projetmobile.data.room.Calendrier
import com.example.projetmobile.data.room.CalendrierDB
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlin.time.TimeMark

class CalendrierDBService(application: Application) : AndroidViewModel(application) {
    private val dao by lazy { CalendrierDB.getDB(application).calendrierDAO() }
    var erreur = mutableStateOf(0)
    var calendrier = mutableStateOf<List<Calendrier>>(emptyList())

    // Ajouter une nouvelle activité
    fun ajouterActivite(t: String) {
        viewModelScope.launch(Dispatchers.IO) {
            if (-1L == dao.addActivite(Activite(titre = t))) erreur.value = 1
            else erreur.value = 2
        }
    }

    // Ajouter un événement
    fun ajouterEvenement(a: String, f: String, t: TimeMark, animal: Int) {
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
                calendrier.value = result as List<Calendrier> // Cast car Room retourne parfois une liste non typée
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
