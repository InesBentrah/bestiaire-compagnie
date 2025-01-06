package bentrah.hamme.projet.form

import android.app.Activity
import android.content.Context
import android.net.Uri
import android.util.Log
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
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.filled.Mode
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import bentrah.hamme.projet.R
import coil.compose.rememberAsyncImagePainter
import java.io.File
import java.io.FileOutputStream
import androidx.compose.material3.RadioButton
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.viewmodel.compose.viewModel

class AnimalForm {

    @Composable
    fun formAnimal(calendrier : CalendrierDBService ,bestiaire: BestiaireDBService ,service : AnimauxDBService, onClose: () -> Unit, e : String, p : String, f : String?, idA : Int, modifier : Boolean, activity : Activity) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            var espece by remember { mutableStateOf(e) }
            var prenom by remember { mutableStateOf(p) }
            var photo by remember { mutableStateOf(f) }
            var nvEspece by remember { mutableStateOf(false) }
            val context = LocalContext.current

            val choixPhoto = rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
                if (uri != null) {
                    val photoPath = savePhoto(
                        context = context,
                        uri = uri,
                        fileName = "animal_${System.currentTimeMillis()}.jpg"
                    )
                    if (photoPath != null) {
                        photo = photoPath // Stocker le chemin sauvegardé dans la base de données
                    } else {
                        Log.e("PhotoPicker", "Erreur lors de la sauvegarde de la photo")
                    }
                } else {
                    Log.e("PhotoPicker", "Aucune photo sélectionnée")
                }
            }


            Column(){
                OutlinedTextField(value = prenom, onValueChange = { prenom = it }, label = { Text("Prénom de votre compagnion") })
                Spacer(modifier = Modifier.height(8.dp))

                val bestiaireViewModel: BestiaireDBService = viewModel()
                val especes by bestiaireViewModel.especes.collectAsState(initial = emptyList())


                LazyVerticalGrid(columns = GridCells.Fixed(4)) {
                    itemsIndexed(especes) { index,especeItem ->
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally, // Centre le contenu horizontalement
                            modifier = Modifier.padding(8.dp) // Ajoute de l'espace autour des éléments
                        ) {
                            RadioButton(
                                selected = espece == especeItem.espece,
                                onClick = { espece = especeItem.espece }
                            )
                            Text(
                                text = especeItem.espece,
                                modifier = Modifier.padding(top = 4.dp), // Espace entre le bouton et le texte
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }

                RadioButton(
                    selected = ("Autre" == espece),
                    onClick = {
                        espece = "Autre"
                        nvEspece = true
                    }
                )
                Text("Autre")
                if(nvEspece) OutlinedTextField(value = espece, onValueChange = { espece = it }, label = { Text("Nouvelle espèce")})
                Spacer(modifier = Modifier.height(8.dp))

                IconButton(onClick = {
                    choixPhoto.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                }) { Icon(Icons.Default.Mode, "Modifier")}

                if (!photo.isNullOrEmpty()) {
                    Image(
                        painter = rememberAsyncImagePainter(photo),
                        contentDescription = "Aperçu de la photo",
                        modifier = Modifier
                            .size(30.dp)
                            .clip(CircleShape)
                            .border(2.dp, Color.Gray, CircleShape),
                        contentScale = ContentScale.Crop
                    )
                }


                Spacer(modifier = Modifier.height(8.dp))
                IconButton(modifier = Modifier.weight(0.3f), onClick = {
                    if(espece.isNotEmpty() && prenom.isNotEmpty()){
                        if(modifier) {
                            if(nvEspece) bestiaire.verifierEtAjouterEspece(espece)
                            val tmp = Animaux(idAnimal = idA,espece=espece,prenom= prenom,photo= photo)
                            service.updateAnimal(tmp)
                            onClose()
                        }
                        else {
                            bestiaire.verifierEtAjouterEspece(espece)
                            service.ajouterAnimal(espece, prenom, photo)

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
        if (!photoURI.isNullOrEmpty() && File(photoURI).exists()) {
            Image(
                painter = rememberAsyncImagePainter(photoURI),
                contentDescription = "Photo de l'animal",
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape)
                    .border(2.dp, Color.Gray, CircleShape),
                contentScale = ContentScale.Crop
            )
        } else {
            // Image par défaut si aucune photo n'est disponible
            Image(
                painter = painterResource(id = R.drawable.animaux),
                contentDescription = "Image par défaut",
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )
        }

    }



    fun savePhoto(context: Context, uri: Uri, fileName: String): String? {
        return try {
            val inputStream = context.contentResolver.openInputStream(uri)
            val file = File(context.filesDir, fileName)
            val outputStream = FileOutputStream(file)

            inputStream?.use { input ->
                outputStream.use { output ->
                    input.copyTo(output)
                }
            }
            file.absolutePath // Retourne le chemin du fichier sauvegardé
        } catch (e: Exception) {
            e.printStackTrace()
            null // Retourne null si une erreur survient
        }
    }


}

