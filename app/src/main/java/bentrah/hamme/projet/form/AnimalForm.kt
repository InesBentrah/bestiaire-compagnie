package bentrah.hamme.projet.form

import android.app.Activity
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import bentrah.hamme.projet.data.room.Animaux
import bentrah.hamme.projet.data.service.AnimauxDBService
import bentrah.hamme.projet.data.service.BestiaireDBService
import bentrah.hamme.projet.data.service.CalendrierDBService
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.filled.Mode
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import bentrah.hamme.projet.R
import coil.compose.rememberAsyncImagePainter

class AnimalForm {

    @Composable
    fun formAnimal(calendrier : CalendrierDBService ,bestiaire: BestiaireDBService ,service : AnimauxDBService, onClose: () -> Unit, e : String, p : String, f : String?, idA : Int, modifier : Boolean, activity : Activity) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            var espece by remember { mutableStateOf(e) }
            var prenom by remember { mutableStateOf(p) }
            var photo by remember { mutableStateOf(f) }

            val choixPhoto = rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
                if (uri != null) photo = uri.toString()
            }

            Column{
                OutlinedTextField(value = prenom, onValueChange = { prenom = it }, label = { Text("Prénom de votre compagnion") })
                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(value = espece, onValueChange = { espece = it }, label = { Text("Espèce de votre copagnion")})
                Spacer(modifier = Modifier.height(8.dp))

                IconButton(onClick = {
                    choixPhoto.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                }) { Icon(Icons.Default.Mode, "Modifier")}

                Spacer(modifier = Modifier.height(8.dp))
                IconButton(modifier = Modifier.weight(0.3f), onClick = {
                    if(espece.isNotEmpty() && prenom.isNotEmpty()){
                        if(modifier) {
                            val tmp = Animaux(idAnimal = idA,espece=espece,prenom= prenom,photo= null)
                            service.updateAnimal(tmp)
                            onClose()
                        }
                        else {
                            bestiaire.verifierEtAjouterEspece(espece)
                            service.ajouterAnimal(espece, prenom, null)
                            onClose()

                        }

                    }
                }) { Icon(Icons.Filled.Add, contentDescription = "Ajouter") }

                Spacer(modifier = Modifier.height(16.dp))
                IconButton(modifier = Modifier.weight(0.3f), onClick = onClose) { Icon(Icons.Filled.ArrowBack, contentDescription = "Retour") }
            }
        }
    }

    @Composable
    fun AfficherPhotoAnimal(photoURI: String?) {
        if (!photoURI.isNullOrEmpty()) {
            var painter = rememberAsyncImagePainter(model = photoURI)
            Image(
                painter = painter,
                contentDescription = "Photo de l'animal",
                modifier = Modifier
                    .size(128.dp)
                    .clip(CircleShape) // Image circulaire
                    .border(2.dp, Color.Gray, CircleShape),
                contentScale = ContentScale.Crop
            )
        } else {
            // Afficher une image par défaut si aucune photo n'est disponible
            Image(
                painter = painterResource(id = R.drawable.animaux), // Remplacez par votre image par défaut
                contentDescription = "Photo par défaut",
                modifier = Modifier
                    .size(128.dp)
                    .clip(CircleShape)
                    .border(2.dp, Color.Gray, CircleShape),
                contentScale = ContentScale.Crop
            )
        }
    }
}

