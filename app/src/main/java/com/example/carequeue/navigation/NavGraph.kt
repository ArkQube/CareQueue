package com.example.carequeue.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.carequeue.screens.PatientDetailScreen
import com.example.carequeue.screens.QueueListScreen
import com.example.carequeue.screens.RegisterPatientScreen
import com.example.carequeue.viewmodel.PatientViewModel

@Composable
fun NavGraph(viewModel: PatientViewModel = viewModel()) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDest = backStackEntry?.destination
    val isDetail = currentDest?.hasRoute<NavRoutes.PatientDetail>() == true

    Scaffold(
        bottomBar = {
            if (!isDetail) {
                NavigationBar {
                    NavigationBarItem(
                        selected = currentDest?.hasRoute<NavRoutes.Queue>() == true,
                        onClick = {
                            navController.navigate(NavRoutes.Queue) {
                                popUpTo(NavRoutes.Queue) { inclusive = false }
                                launchSingleTop = true
                            }
                        },
                        icon = { Icon(Icons.Default.Home, contentDescription = "Queue") },
                        label = { Text("Queue") }
                    )
                    NavigationBarItem(
                        selected = currentDest?.hasRoute<NavRoutes.Register>() == true,
                        onClick = {
                            navController.navigate(NavRoutes.Register) {
                                popUpTo(NavRoutes.Queue) { inclusive = false }
                                launchSingleTop = true
                            }
                        },
                        icon = { Icon(Icons.Default.Add, contentDescription = "Register") },
                        label = { Text("Register") }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = NavRoutes.Queue,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable<NavRoutes.Queue> {
                QueueListScreen(
                    viewModel = viewModel,
                    onPatientClick = { id ->
                        navController.navigate(NavRoutes.PatientDetail(id))
                    }
                )
            }
            composable<NavRoutes.Register> {
                RegisterPatientScreen(
                    viewModel = viewModel,
                    onSaved = {
                        navController.navigate(NavRoutes.Queue) {
                            popUpTo(NavRoutes.Queue) { inclusive = false }
                            launchSingleTop = true
                        }
                    }
                )
            }
            composable<NavRoutes.PatientDetail> { entry ->
                val route = entry.toRoute<NavRoutes.PatientDetail>()
                PatientDetailScreen(
                    patientId = route.patientId,
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}
