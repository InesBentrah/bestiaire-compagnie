package bentrah.hamme.projet.form

import android.icu.util.Calendar
import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import bentrah.hamme.projet.data.room.Calendrier
import bentrah.hamme.projet.data.service.CalendrierDBService
import androidx.compose.material3.TimePicker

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

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun formEvent(service : CalendrierDBService, onClose: () -> Unit, a : String, f : String, t : String, animal : String, idE : Int, modifier : Boolean) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            var activity by remember { mutableStateOf(a) }
            var freq by remember { mutableStateOf(f) }
            var time by remember { mutableStateOf(t) }
            var animal by remember { mutableStateOf(animal) }


            Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())){
                OutlinedTextField(value = activity, onValueChange = { activity = it }, label = { Text("Nom de l'activité") })
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = "Sélectionnez la fréquence", fontSize = 16.sp)
                Row {
                    RadioButtonGroup(
                        options = listOf("Hebdomadaire", "Quotidien", "Unique"),
                        selectedOption = freq,
                        onOptionSelected = { freq = it }
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                val currentTime = Calendar.getInstance()

                val tmp = rememberTimePickerState(
                    initialHour = currentTime.get(Calendar.HOUR_OF_DAY),
                    initialMinute = currentTime.get(Calendar.MINUTE),
                    is24Hour = true
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    TimePicker(state = tmp, modifier = Modifier.weight(1f))
                    Button(
                        onClick = {
                            time = String.format("%02d:%02d", tmp.hour, tmp.minute)
                        },
                        modifier = Modifier.padding(start = 16.dp)
                    ) {
                        Text("Confirmer")
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(value = animal, onValueChange = { animal = it }, label = { Text("Animal") }) // faire en sorte de recuperer tout les animaux et de les proposer

                IconButton(modifier = Modifier.align(Alignment.CenterHorizontally), onClick = {
                    if(activity.isNotEmpty() && freq.isNotEmpty() && time.isNotEmpty() && animal.isNotEmpty()){
                        if(modifier) {
                            val tmp = Calendrier(idE, activity, freq, time, animal)
                            service.updateActivite(tmp)
                            onClose()
                        } else{
                            service.ajouterEvenement(activity, freq, time, animal)
                            onClose()
                        }
                    }else{
                        Log.e("FormEvent", "Tous les champs doivent être remplis")
                    }
                }) { Icon(Icons.Filled.Add, contentDescription = "Ajouter") }}

            Spacer(modifier = Modifier.height(16.dp))
            IconButton(modifier = Modifier.weight(0.3f), onClick = onClose) { Icon(Icons.Filled.ArrowBack, contentDescription = "Retour") }
        }

    }

    @Composable
    fun RadioButtonGroup(options: List<String>, selectedOption: String, onOptionSelected: (String) -> Unit) {
        Column {
            options.forEach { option ->
                Row {
                    RadioButton(selected = option == selectedOption, onClick = { onOptionSelected(option) })
                    Text(option)
                }
            }
        }
    }
}