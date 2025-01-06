package bentrah.hamme.projet

import android.app.Activity
import android.content.res.Resources
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.isSystemInDarkTheme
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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import android.util.Log
import androidx.compose.foundation.lazy.LazyRow
import androidx.core.app.ActivityCompat.recreate
import androidx.navigation.NavController
import bentrah.hamme.projet.data.room.Animaux
import bentrah.hamme.projet.data.room.Calendrier
import bentrah.hamme.projet.data.service.AnimauxDBService
import bentrah.hamme.projet.data.service.BestiaireDBService
import bentrah.hamme.projet.data.service.CalendrierDBService
import bentrah.hamme.projet.form.ActiviteForm
import bentrah.hamme.projet.form.AnimalForm
import coil.compose.rememberAsyncImagePainter
import coil.request.ImageRequest

private var isDarkTheme = false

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
    val calendrierViewModel: CalendrierDBService= viewModel()
    // Initialisation unique
    LaunchedEffect(Unit) {
        bestiaireViewModel.verifierEtAjouterEspece("Chat")
        bestiaireViewModel.verifierEtAjouterEspece("Chien")
        bestiaireViewModel.verifierEtAjouterEspece("Lapin")
        bestiaireViewModel.verifierEtAjouterEspece("Poisson")
        bestiaireViewModel.verifierEtAjouterEspece("Hamstère")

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
    NavigationBarItem(selected = currentRoute == "settings",
        onClick = { navController.navigate("settings") { popUpTo("home") } },
        icon = { Icon(Icons.Filled.Settings, "settings") }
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

        composable("settings") { PageSettings() }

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
    var isFormVisible = remember { mutableStateOf(false) }
    var animalToEdit by remember { mutableStateOf<Animaux?>(null) }
    val selectedAnimals = remember { mutableStateListOf<Int>() }
    val bestiaireViewModel: BestiaireDBService = viewModel()
    val calendrierViewModel:CalendrierDBService= viewModel()
    val activity = LocalContext.current as Activity

    Scaffold(
        floatingActionButton = {
            if (!isFormVisible.value) {
                FloatingActionButton(onClick = {
                    isFormVisible.value = true
                }) {
                    Icon(Icons.Default.Add, contentDescription = "Ajouter un animal")
                }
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            if (isFormVisible.value) {
                // Affiche le formulaire
                val animal = animalToEdit
                AnimalForm().formAnimal(
                    calendrier= calendrierViewModel,
                    bestiaire = bestiaireViewModel,
                    service = animauxViewModel,
                    onClose = { isFormVisible.value = false; animalToEdit = null },
                    e = animal?.espece ?: "",
                    p = animal?.prenom ?: "",
                    f = animal?.photo ?: "",
                    idA = animal?.idAnimal ?: 0,
                    modifier = animal != null,
                    activity = activity
                )
            } else {
                LazyColumn(contentPadding = innerPadding) {
                    itemsIndexed(animaux) { index, animal ->

                        val isSelected = selectedAnimals.contains(animal.idAnimal)
                        val backgroundColor = when {
                            isSelected -> MaterialTheme.colorScheme.error.copy(alpha = 0.2f) // Rouge clair pour les sélectionnés
                            index % 2 == 0 -> MaterialTheme.colorScheme.primary.copy(alpha = 0.3f) // Alternance des couleurs
                            else -> MaterialTheme.colorScheme.secondary.copy(alpha = 0.3f)
                        }

                        Surface(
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
                                    Icon(
                                        Icons.Default.Info,
                                        contentDescription = "Voir les détails"
                                    )
                                }
                                Spacer(modifier = Modifier.width(10.dp))
                                AfficherPhotoAnimalPetite(animal.photo)
                                Spacer(modifier = Modifier.width(10.dp))
                                Column(
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text(
                                        animal.prenom,
                                        style = MaterialTheme.typography.titleMedium
                                    )
                                    Text(animal.espece, style = MaterialTheme.typography.bodyMedium)
                                }
                                Spacer(modifier = Modifier.width(16.dp))

                                IconButton(onClick = {
                                    isFormVisible.value = true;
                                    animalToEdit = animal
                                }) { Icon(Icons.Default.ModeEdit, contentDescription = "Modifier", tint = Color.Gray) }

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
    val calendrierViewModel: CalendrierDBService = viewModel()
    LaunchedEffect(animalId){
        animauxViewModel.getAnimal(null,animalId.toInt())
    }
    val animal = animauxViewModel.animalDetail.value
    LaunchedEffect(animal?.prenom) {
        animal?.prenom?.let { calendrierViewModel.getCalendar(it) }
    }

    val calendrier by calendrierViewModel.calendrierAnimal.collectAsState(initial = emptyList())

    Scaffold(

    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            AnimalForm().AfficherPhotoAnimal(photoURI = animal?.photo)
            // Informations de l'animal
            Column {
                Text("Nom : ${animal?.prenom}", style = MaterialTheme.typography.titleMedium)
                Text("Espèce : ${animal?.espece}", style = MaterialTheme.typography.bodyMedium)
            }

            // Liste des activités
            Text("Liste des activités", style = MaterialTheme.typography.titleLarge)
            LazyColumn {
                items(calendrier) { event ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "${event.activite} - ${event.animal}",
                                    style = MaterialTheme.typography.bodyLarge
                                )
                                Text(
                                    text = "${event.freq} - ${event.time}",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                            IconButton(onClick = {
                                Log.d("PageActivite", "Suppression de l'événement : ${event.idEvent}")
                                calendrierViewModel.supprimerEvenement(event.idEvent)
                            }) {
                                Icon(
                                    Icons.Default.Delete,
                                    contentDescription = "Supprimer",
                                    tint = Color.Red
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AfficherPhotoAnimalPetite(photoURI: String?) {
    val painter = rememberAsyncImagePainter(
        model = ImageRequest.Builder(LocalContext.current)
            .data(photoURI)
            .crossfade(true)
            .error(R.drawable.animaux) // Image par défaut en cas d'erreur de chargement
            .build()
    )

    Image(
        painter = painter,
        contentDescription = "Photo de l'animal",
        modifier = Modifier
            .size(128.dp)
            .clip(CircleShape)
            .border(2.dp, Color.Gray, CircleShape),
        contentScale = ContentScale.Crop
    )
}

fun isResourceValid(resId: Int): Boolean {
    return try {
        resId != 0 && resId != -1
    } catch (e: Resources.NotFoundException) {
        false
    }
}

@Composable
// Liste de toutes les activités à venir trier par ordre chronologique + bouton d'ajout d'une activité (avec selection d'un animal)
fun PageActivite(modifier: Modifier = Modifier) {
    val calendrierViewModel: CalendrierDBService = viewModel()
    val calendrier by calendrierViewModel.calendrier.collectAsState(initial = emptyList())
    val erreur = calendrierViewModel.erreur.value
    var eventToEdit by remember { mutableStateOf<Calendrier?>(null) }

    // État pour gérer l'affichage du formulaire
    val isFormVisible = remember { mutableStateOf(false) }
    Scaffold(
        floatingActionButton = {
            if (!isFormVisible.value) {
                FloatingActionButton(onClick = {
                    isFormVisible.value = true
                    eventToEdit = null
                }) {
                    Icon(Icons.Default.Add, contentDescription = "Ajouter un animal")
                }
            }
        }
    ) { innerPadding ->
        Column(modifier = modifier.padding((innerPadding))) {
            if (isFormVisible.value) {
                // Afficher le formulaire d'ajout ou modification d'une activité
                val event = eventToEdit
                ActiviteForm().formEvent(
                    service = calendrierViewModel,
                    onClose = {
                        isFormVisible.value = false
                        eventToEdit = null
                    },
                    a = event?.activite?: "",
                    f = event?.freq?: "",
                    t = event?.time?: "",
                    animal = event?.animal?: "",
                    idE = event?.idEvent?: 0,
                    modifier = event != null, // Ajouter un événement, pas modifier
                )
            } else {
                // Afficher la liste des activités
                Text("Liste des activités", style = MaterialTheme.typography.titleLarge)
                LazyColumn {
                    items(calendrier) { event ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "${event.activite} - ${event.animal}",
                                        style = MaterialTheme.typography.bodyLarge
                                    )
                                    Text(
                                        text = "${event.freq} - ${event.time}",
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                }
                                IconButton(onClick = {
                                    calendrierViewModel.supprimerEvenement(event.idEvent)
                                }) {
                                    Icon(
                                        Icons.Default.Delete,
                                        contentDescription = "Supprimer",
                                        tint = Color.Red
                                    )
                                }

                                IconButton(onClick = {
                                    isFormVisible.value = true
                                    eventToEdit = event
                                }) {
                                    Icon(
                                        Icons.Default.ModeEdit,
                                        contentDescription = "Modifier",
                                        tint = Color.Gray
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = { isFormVisible.value = true }) {
                    Text("Ajouter une nouvelle activité")
                }

                when (erreur) {
                    1 -> Text("Erreur lors de l'ajout de l'activité", color = Color.Red)
                    2 -> Text("Événement ajouté avec succès", color = Color.Green)
                }
            }
        }
    }
}

@Composable
// Page contenant la selection d'un thème + modification de la taille de l'écriture ( + activation des notifications ?)
fun PageSettings(modifier: Modifier = Modifier){

    val serviceE : CalendrierDBService = viewModel()
    val serviceA : AnimauxDBService = viewModel()
    var fontSize by remember { mutableStateOf(16.sp) }

    Column(modifier = modifier.padding(16.dp)){
         Text("Thème de l'application", style = MaterialTheme.typography.titleSmall)
         Button(onClick = {

         }){
             val t = if(!isDarkTheme) "sombre" else "clair"
             Text("Passer au thème $t")
         }

         Text("Taille de l'écriture", style = MaterialTheme.typography.titleSmall)
         /*LazyRow{
             Button(onClick = { fontSize = 20.sp }) { Text("Grand") }
             Button(onClick = { fontSize = 16.sp }) { Text("Moyen") }
             Button(onClick = { fontSize = 12.sp }) { Text("Petit") }
         }*/

        Text("Supprimer toutes les activités", style = MaterialTheme.typography.titleSmall)
        Button(onClick = { serviceE.suppAllActivity() }){ Text("Supprimer") }

        Text("Supprimer toutes les animaux", style = MaterialTheme.typography.titleSmall)
        Button(onClick = { serviceA.suppAllAnimaux() }){ Text("Supprimer") }
    }
}






