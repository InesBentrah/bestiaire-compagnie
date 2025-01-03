package bentrah.hamme.projet.form

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import bentrah.hamme.projet.data.room.Calendrier
import bentrah.hamme.projet.data.service.CalendrierDBService

class ActiviteForm {

    @Composable
    // Fiche avec toutes les informations sur une activité
    fun FicheCalendrier(event: Calendrier, modifier: Modifier = Modifier, onClose: () -> Unit, service : CalendrierDBService) {
        Column(modifier = modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(text = "Événement : ${event.activite}", style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(8.dp))

            Text(text = "Animal : ${event.animal}", style = MaterialTheme.typography.bodyLarge)
            Spacer(modifier = Modifier.height(8.dp))

            Text(text = "Fréquence : ${event.freq}", style = MaterialTheme.typography.bodyLarge)
            Spacer(modifier = Modifier.height(8.dp))

            Text(text = "Heure : ${event.time}", style = MaterialTheme.typography.bodyLarge)
            Spacer(modifier = Modifier.height(16.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                Button(onClick = { service.supprimerEvenement(event.idEvent) }, colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.error)) {
                    Icon(Icons.Default.Delete, contentDescription = "Supprimer")
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Supprimer")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = onClose) { Text("Retour à la liste") }
        }
    }

}