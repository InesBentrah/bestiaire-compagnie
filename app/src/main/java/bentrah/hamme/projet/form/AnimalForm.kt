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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.unit.dp
import bentrah.hamme.projet.R
import bentrah.hamme.projet.data.room.Animaux
import bentrah.hamme.projet.data.service.AnimauxDBService
import java.io.File
import java.io.FileOutputStream

class AnimalForm {

    // Fonction qui donne le chemin absolue vers l'image séléctionnée
    fun photoAnimalToDB(context : Context, p : Uri, fic : String) : String? {
        val file = File(context.filesDir, fic)
        return try {
            context.contentResolver.openInputStream(p)?.use {
                inputStream -> FileOutputStream(file).use {
                    outputStream -> inputStream.copyTo(outputStream)
                }
            }

            file.absolutePath
        } catch(e : Exception){
            e.printStackTrace()
            null
        }
    }

    //@Composable
    // Affichage de la fiche d'un animal (avec possibilité de supprimer l'animal) -> voir pour la modification
    /*fun FicheAnimal(animal: Animaux, modifier: Modifier = Modifier, service: AnimauxDBService, onClose: () -> Unit) {
        Column(modifier = modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            val bitmap = remember { BitmapFactory.decodeFile(animal.photo) }
            Image(
                bitmap = bitmap?.asImageBitmap() ?: ImageBitmap.imageResource(id = R.drawable.defaut),
                contentDescription = animal.prenom,
                modifier = Modifier.size(128.dp).padding(bottom = 16.dp)
            )

            Text(text = animal.prenom, style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(8.dp))

            Text(text = "Espèce : ${animal.espece}", style = MaterialTheme.typography.bodyLarge)
            Spacer(modifier = Modifier.height(16.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                Button(onClick = { service.updateAnimal(animal) }) {
                    Icon(Icons.Default.Edit, contentDescription = "Modifier")
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Modifier")
                }
                Button(onClick = { service.supprimerAnimal(animal.idAnimal) }, colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.error)) {
                    Icon(Icons.Default.Delete, contentDescription = "Supprimer")
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Supprimer")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = onClose) { Text("Retour à la liste") }
        }
    }*/
}
