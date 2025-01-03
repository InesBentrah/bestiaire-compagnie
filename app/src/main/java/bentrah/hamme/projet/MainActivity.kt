package bentrah.hamme.projet

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import bentrah.hamme.projet.data.service.AnimauxDBService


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
    title = {Text("Acceuil", style = MaterialTheme.typography.displayLarge)},
    colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
)

@Composable
fun MonAppli(windowSizeClass: WindowSizeClass = currentWindowAdaptiveInfo().windowSizeClass){
    if(windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.COMPACT) AppliPortrait()
    else AppliPaysage()
}

@Composable
fun bottomBar(navController: NavHostController) = NavigationBar {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    NavigationBarItem(selected = currentRoute == "home",
        onClick = { navController.navigate("home") { launchSingleTop = true } },
        icon = { Icon(Icons.Filled.Pets, "home") }
    )
    NavigationBarItem(selected = currentRoute == "calendar",
        onClick = { navController.navigate("calendar") { popUpTo("home") } },
        icon = { Icon(Icons.Filled.DateRange, "calendar") }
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
            composable("home") { EcranAcceuil() }
            composable("calendar") { PageActivite() }
            composable("settings") { PageSettings() }
    }

    }
}

annotation class AndroidEntryPoint

@Composable
fun AppliPaysage(){
    val snackbarHostState = remember { SnackbarHostState() }
    Scaffold(modifier = Modifier.fillMaxSize(),
        topBar = { topBar() },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) {
        innerPadding -> Row(modifier = Modifier.padding(innerPadding)){
            EcranAcceuil(modifier = Modifier.weight(1F))
            PageActivite(modifier = Modifier.weight(1F))
        }
    }
}

@Composable
// Affichage de la liste des animaux + bouton d'ajout pour un nouvel animal
fun EcranAcceuil(model: AnimauxDBService= viewModel(), modifier: Modifier = Modifier) {

    val animaux by model.animaux.collectAsState(initial = emptyList())
    val erreur=model.erreur.value
    Column(modifier = modifier.padding(16.dp)) {
        Text("Liste des animaux", style = MaterialTheme.typography.titleLarge)
        LazyColumn {
            items(animaux) { animal ->
                Text(
                    text = "${animal.prenom} (${animal.espece})",
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
                IconButton(onClick = {
                    model.supprimerAnimal(animal.idAnimal)
                }) {
                    Icon(Icons.Default.Delete, contentDescription = "Supprimer")
                }
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            model.ajouterAnimal("Chat", "Mimi", R.drawable.mimi)
        }) {
            Text("Ajouter un nouvel animal")
        }

        when (erreur) {
            1 -> Text("Erreur lors de l'ajout de l'animal", color = Color.Red)
            2 -> Text("Animal ajouté avec succès", color = Color.Green)
        }
    }

}

@Composable
// Liste de toutes les activités à venir trier par ordre chronologique + bouton d'ajout d'une activité (avec selection d'un animal)
fun PageActivite(modifier: Modifier = Modifier){

}

@Composable
// Page contenant la selection d'un thème + modification de la taille de l'écriture ( + activation des notifications ?)
fun PageSettings(modifier: Modifier = Modifier){

}

