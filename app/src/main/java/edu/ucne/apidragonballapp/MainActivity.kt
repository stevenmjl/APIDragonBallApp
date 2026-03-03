package edu.ucne.apidragonballapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import dagger.hilt.android.AndroidEntryPoint
import edu.ucne.apidragonballapp.presentation.detail.PlanetDetailScreen
import edu.ucne.apidragonballapp.presentation.list.PlanetListScreen
import edu.ucne.apidragonballapp.presentation.navigation.Screen
import edu.ucne.apidragonballapp.ui.theme.APIDragonBallAppTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            APIDragonBallAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    NavHost(
                        navController = navController,
                        startDestination = Screen.PlanetList
                    ) {
                        composable<Screen.PlanetList> {
                            PlanetListScreen(
                                onPlanetClick = { planetId ->
                                    navController.navigate(Screen.PlanetDetail(planetId))
                                }
                            )
                        }
                        composable<Screen.PlanetDetail> {
                            PlanetDetailScreen(
                                onBack = {
                                    navController.popBackStack()
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}