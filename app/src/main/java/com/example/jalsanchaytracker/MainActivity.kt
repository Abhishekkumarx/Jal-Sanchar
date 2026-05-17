package com.example.jalsanchaytracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.jalsanchaytracker.data.database.AppDatabase
import com.example.jalsanchaytracker.data.repository.WaterRepository
import com.example.jalsanchaytracker.ui.screens.*
import com.example.jalsanchaytracker.ui.theme.JalSanchayTrackerTheme
import com.example.jalsanchaytracker.ui.viewmodel.WaterViewModel
import com.example.jalsanchaytracker.ui.viewmodel.WaterViewModelFactory

sealed class Screen(val route: String, val title: String, val icon: androidx.compose.ui.graphics.vector.ImageVector) {
    object Dashboard : Screen("dashboard", "Home", Icons.Filled.Home)
    object AddRainfall : Screen("add_rainfall", "Add", Icons.Filled.Add)
    object Reports : Screen("reports", "Reports", Icons.Filled.BarChart)
    object Tips : Screen("tips", "Tips", Icons.Filled.Lightbulb)
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = AppDatabase.getDatabase(this)
        val repository = WaterRepository(database.waterDao())
        val viewModelFactory = WaterViewModelFactory(repository)
        val viewModel: WaterViewModel by viewModels { viewModelFactory }

        setContent {
            JalSanchayTrackerTheme {
                val userSetup by viewModel.userSetup.collectAsState()
                
                if (userSetup == null) {
                    UserSetupScreen(viewModel = viewModel, onSetupComplete = {})
                } else {
                    MainScreen(viewModel)
                }
            }
        }
    }
}

@Composable
fun MainScreen(viewModel: WaterViewModel) {
    val navController = rememberNavController()
    val items = listOf(Screen.Dashboard, Screen.AddRainfall, Screen.Reports, Screen.Tips)

    Scaffold(
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination
                items.forEach { screen ->
                    NavigationBarItem(
                        icon = { Icon(screen.icon, contentDescription = null) },
                        label = { Text(screen.title) },
                        selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(navController, startDestination = Screen.Dashboard.route, Modifier.padding(innerPadding)) {
            composable(Screen.Dashboard.route) { DashboardScreen(viewModel) }
            composable(Screen.AddRainfall.route) { AddRainfallScreen(viewModel) }
            composable(Screen.Reports.route) { ReportsScreen(viewModel) }
            composable(Screen.Tips.route) { TipsScreen() }
        }
    }
}
