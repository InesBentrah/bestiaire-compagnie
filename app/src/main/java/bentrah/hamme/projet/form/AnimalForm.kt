package bentrah.hamme.projet.form

import android.content.Context
import android.graphics.BitmapFactory
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.unit.dp
import bentrah.hamme.projet.R
import bentrah.hamme.projet.data.room.Animaux
import bentrah.hamme.projet.data.service.AnimauxDBService
import java.io.File
import java.io.FileOutputStream

@Composable
fun AnimalForm(onSubmit: (String, String, Int?) -> Unit, modifier: Modifier = Modifier) {
    /*
    var espece by remember { mutableStateOf("") }
    var prenom by remember { mutableStateOf("") }
    var photo by remember { mutableStateOf<Int?>(null) }
    var showError by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .padding(16.dp)
            .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Champ pour l'espèce
        OutlinedTextField(
            value = espece,
            onValueChange = { espece = it },
            label = { Text("Espèce") },
            isError = showError && espece.isEmpty(),
            modifier = Modifier.fillMaxWidth()
        )

        // Champ pour le prénom
        OutlinedTextField(
            value = prenom,
            onValueChange = { prenom = it },
            label = { Text("Prénom") },
            isError = showError && prenom.isEmpty(),
            modifier = Modifier.fillMaxWidth()
        )

        // Placeholder pour une sélection de photo
        Button(onClick = {
            // Simuler une photo (ou intégrer un vrai sélecteur)
            photo = R.drawable.placeholder_image // Remplacez par une logique réelle
        }) {
            Text("Ajouter une photo")
        }

        // Texte pour afficher l'état de la photo
        Text(text = if (photo != null) "Photo ajoutée" else "Aucune photo")

        // Bouton pour soumettre
        Button(
            onClick = {
                if (espece.isNotEmpty() && prenom.isNotEmpty()) {
                    onSubmit(espece, prenom, photo)
                } else {
                    showError = true
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Ajouter l'animal")
        }

        // Affiche un message d'erreur si les champs sont vides
        if (showError) {
            Text("Veuillez remplir tous les champs obligatoires", color = Color.Red)
        }
    }*/
}
