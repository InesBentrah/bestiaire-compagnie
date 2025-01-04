package bentrah.hamme.projet

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.window.core.layout.WindowSizeClass
import androidx.window.core.layout.WindowWidthSizeClass
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import bentrah.hamme.projet.ui.theme.ProjetTheme
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role.Companion.Checkbox
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import bentrah.hamme.projet.data.room.Calendrier
import bentrah.hamme.projet.data.service.AnimauxDBService
import bentrah.hamme.projet.data.service.BestiaireDBService
import bentrah.hamme.projet.data.service.CalendrierDBService
import bentrah.hamme.projet.form.ActiviteForm
import bentrah.hamme.projet.form.AnimalForm
import kotlinx.coroutines.flow.StateFlow


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProjetTheme {
                MonAppli()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun topBar() = TopAppBar(
    title = {Text("PetOrganize", style = MaterialTheme.typography.titleSmall, color =  Color.Gray)},
    colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
)

@Composable
fun MonAppli(windowSizeClass: WindowSizeClass = currentWindowAdaptiveInfo().windowSizeClass){
    val animauxViewModel: AnimauxDBService = viewModel()
    val bestiaireViewModel: BestiaireDBService = viewModel()

    // Initialisation unique
    LaunchedEffect(Unit) {
        bestiaireViewModel.verifierEtAjouterEspece("Chat")
        bestiaireViewModel.verifierEtAjouterEspece("Chien")
        bestiaireViewModel.verifierEtAjouterEspece("Lapin")

        animauxViewModel.ajouterAnimal("Chat", "Mimi", R.drawable.mimi)
        animauxViewModel.ajouterAnimal("Chien", "Ralf", null)
        animauxViewModel.ajouterAnimal("Chat", "Ikky", R.drawable.ikky)
        animauxViewModel.ajouterAnimal("Chien", "Swing", R.drawable.swing)
        animauxViewModel.ajouterAnimal("Lapin", "Sprite", R.drawable.sprite)
    }
    AppliPortrait()
}

@Composable
fun bottomBar(navController: NavHostController) = NavigationBar {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    NavigationBarItem(selected = currentRoute == "home",
        onClick = { navController.navigate("home") { launchSingleTop = true } },
        icon = { Icon(Icons.Filled.Pets, "home") }
    )
    NavigationBarItem(selected = currentRoute == "calendrier",
        onClick = { navController.navigate("calendrier") { popUpTo("home") } },
        icon = { Icon(Icons.Filled.DateRange, "calendrier") }
    )

}

@AndroidEntryPoint
@Composable
fun AppliPortrait(){
    val snackbarHostState = remember { SnackbarHostState() }
    val navController = rememberNavController()
    Scaffold(modifier = Modifier.fillMaxSize(),
        topBar = { topBar() },
        bottomBar = { bottomBar(navController) },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) {
            innerPadding -> NavHost(navController = navController, startDestination = "home", modifier = Modifier.padding(innerPadding)
    ){
        // Écran d'accueil
        composable("home") { EcranAccueil(navController) }

        //Ecran pour affichier Calendrien
        composable("calendrier") { PageActivite() }

        // Écran pour ajouter un animal
        /*
        composable("addAnimal") { AjouterAnimalScreen(navController) }*/

        // Écran pour afficher la fiche d'un animal

        composable("animalDetails/{animalId}") { backStackEntry ->
            val animalId = backStackEntry.arguments?.getString("animalId")
            animalId?.let {
                FicheAnimalScreen(animalId = it, navController = navController)
            }
        }

        // Écran pour éditer une activité
        /*
        composable("editActivity/{animalId}/{activityId}") { backStackEntry ->
            val animalId = backStackEntry.arguments?.getString("animalId")
            val activityId = backStackEntry.arguments?.getString("activityId")
            if (animalId != null && activityId != null) {
                EditerActiviteScreen(animalId, activityId, navController)
            }
        }*/
    }

    }
}

annotation class AndroidEntryPoint







@Composable
fun EcranAccueil(navController: NavController) {
    val animauxViewModel: AnimauxDBService = viewModel()
    val animaux by animauxViewModel.animaux.collectAsState(initial = emptyList())

    val selectedAnimals = remember { mutableStateListOf<Int>() }
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { navController.navigate("addAnimal") }) {
                Icon(Icons.Default.Add, contentDescription = "Ajouter un animal")
            }
        },
        bottomBar = {
            if (selectedAnimals.isNotEmpty()) {
                Button(
                    onClick = {
                        // Supprime tous les animaux sélectionnés
                        selectedAnimals.forEach { animauxViewModel.supprimerAnimal(it) }
                        selectedAnimals.clear()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Text("Supprimer les animaux sélectionnés (${selectedAnimals.size})")
                }
            }
        }
    ) { innerPadding ->
        LazyColumn(contentPadding = innerPadding) {
            itemsIndexed(animaux) { index, animal ->

                val isSelected = selectedAnimals.contains(animal.idAnimal)
                val backgroundColor = when {
                    isSelected -> MaterialTheme.colorScheme.error.copy(alpha = 0.2f) // Rouge clair pour les sélectionnés
                    index % 2 == 0 -> MaterialTheme.colorScheme.primary.copy(alpha = 0.3f) // Alternance des couleurs
                    else -> MaterialTheme.colorScheme.secondary.copy(alpha = 0.3f)
                }

                Surface (
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                            .background(backgroundColor),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(onClick = { navController.navigate("animalDetails/${animal.idAnimal}") }) {
                            Icon(Icons.Default.Info, contentDescription = "Voir les détails")
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        AfficherPhotoAnimalPetite(animal?.photo)
                        Spacer(modifier = Modifier.width(10.dp))
                        Column(
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(animal.prenom, style = MaterialTheme.typography.titleMedium)
                            Text(animal.espece, style = MaterialTheme.typography.bodyMedium)
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Checkbox(
                            checked = selectedAnimals.contains(animal.idAnimal),
                            onCheckedChange = { isChecked ->
                                if (isChecked) {
                                    selectedAnimals.add(animal.idAnimal)
                                } else {
                                    selectedAnimals.remove(animal.idAnimal)
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}
/*
@Composable
fun AjouterAnimalScreen(navController: NavController) {
    val animauxViewModel: AnimauxDBService = viewModel()
    AnimalForm(
        onSubmit = { espece, prenom, photo ->
            animauxViewModel.ajouterAnimal(espece, prenom, photo)
            navController.popBackStack()
        }
    )
}

@Composable
fun EditerActiviteScreen(navController: NavController) {
    val animauxViewModel: AnimauxDBService = viewModel()
    ActiviteForm(
        onSubmit = { espece, prenom, photo ->
            animauxViewModel.ajouterAnimal(espece, prenom, photo)
            navController.popBackStack()
        }
    )
}*/
@Composable
fun FicheAnimalScreen(animalId: String, navController: NavController) {
    val animauxViewModel: AnimauxDBService = viewModel()
    LaunchedEffect(animalId){
        animauxViewModel.getAnimal(null,animalId.toInt())
    }
    val animal = animauxViewModel.animalDetail.value
    val calendrierViewModel: CalendrierDBService = viewModel()
    val calendrier by calendrierViewModel.calendrier.collectAsState(initial = emptyList())

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { /* Ajouter une nouvelle activité */ }) {
                Icon(Icons.Default.Add, contentDescription = "Ajouter une activité")
            }
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            AfficherPhotoAnimal(photoId = animal?.photo)
            // Informations de l'animal
            Column {
                Text("Nom : ${animal?.prenom}", style = MaterialTheme.typography.titleMedium)
                Text("Espèce : ${animal?.espece}", style = MaterialTheme.typography.bodyMedium)
            }

            // Liste des activités
            LazyColumn {
                items(calendrier) { event ->
                    Text("Activité : ${event.activite}, Horaire : ${event.time}")

                    IconButton(onClick = { /* Supprimer l'activité */ }) {
                        Icon(Icons.Default.Delete, contentDescription = "Supprimer")
                    }


                }
            }
        }
    }
}

@Composable
fun AfficherPhotoAnimal(photoId: Int?) {
    if (photoId != null) {
        Image(
            painter = painterResource(id = photoId),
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

@Composable
fun AfficherPhotoAnimalPetite(photoId: Int?) {
    if (photoId != null) {
        Image(
            painter = painterResource(id = photoId),
            contentDescription = "Photo de l'animal",
            modifier = Modifier
                .size(70.dp)
                .clip(RectangleShape)
                .border(2.dp, Color.Gray, RectangleShape),
            contentScale = ContentScale.Crop
        )
    } else {
        // Afficher une image par défaut si aucune photo n'est disponible
        Image(
            painter = painterResource(id = R.drawable.animaux), // Remplacez par votre image par défaut
            contentDescription = "Photo par défaut",
            modifier = Modifier
                .size(70.dp)
                .clip(RectangleShape)
                .border(2.dp, Color.Gray, RectangleShape),
            contentScale = ContentScale.Crop
        )
    }
}

@Composable
// Liste de toutes les activités à venir trier par ordre chronologique + bouton d'ajout d'une activité (avec selection d'un animal)
fun PageActivite(modifier: Modifier = Modifier){

}




