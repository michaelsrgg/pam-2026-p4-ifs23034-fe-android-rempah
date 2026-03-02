package org.delcom.pam_p4_ifs23034.ui

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import org.delcom.pam_p4_ifs23034.helper.ConstHelper
import org.delcom.pam_p4_ifs23034.ui.components.CustomSnackbar
import org.delcom.pam_p4_ifs23034.ui.screens.*
import org.delcom.pam_p4_ifs23034.ui.viewmodels.PlantViewModel
import org.delcom.pam_p4_ifs23034.ui.viewmodels.SpiceViewModel

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun UIApp(
    navController: NavHostController = rememberNavController(),
    plantViewModel: PlantViewModel,
    spiceViewModel: SpiceViewModel
) {
    val snackbarHostState = remember { SnackbarHostState() }

    Scaffold(
        snackbarHost = {
            SnackbarHost(snackbarHostState) { snackbarData ->
                CustomSnackbar(snackbarData, onDismiss = { snackbarHostState.currentSnackbarData?.dismiss() })
            }
        }
    ) { _ ->
        NavHost(
            navController = navController,
            startDestination = ConstHelper.RouteNames.Home.path,
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF7F8FA))
        ) {
            composable(ConstHelper.RouteNames.Home.path) {
                HomeScreen(navController = navController)
            }

            composable(ConstHelper.RouteNames.Profile.path) {
                ProfileScreen(navController = navController, plantViewModel = plantViewModel)
            }

            composable(ConstHelper.RouteNames.Plants.path) {
                PlantsScreen(navController = navController, plantViewModel = plantViewModel)
            }

            composable(ConstHelper.RouteNames.PlantsAdd.path) {
                PlantsAddScreen(navController = navController, snackbarHost = snackbarHostState, plantViewModel = plantViewModel)
            }

            composable(
                route = ConstHelper.RouteNames.PlantsDetail.path,
                arguments = listOf(navArgument("plantId") { type = NavType.StringType })
            ) { backStackEntry ->
                val plantId = backStackEntry.arguments?.getString("plantId") ?: ""
                PlantsDetailScreen(navController = navController, snackbarHost = snackbarHostState, plantViewModel = plantViewModel, plantId = plantId)
            }

            composable(
                route = ConstHelper.RouteNames.PlantsEdit.path,
                arguments = listOf(navArgument("plantId") { type = NavType.StringType })
            ) { backStackEntry ->
                val plantId = backStackEntry.arguments?.getString("plantId") ?: ""
                PlantsEditScreen(navController = navController, snackbarHost = snackbarHostState, plantViewModel = plantViewModel, plantId = plantId)
            }

            // Spices
            composable(ConstHelper.RouteNames.Spices.path) {
                SpicesScreen(navController = navController, spiceViewModel = spiceViewModel)
            }

            composable(ConstHelper.RouteNames.SpicesAdd.path) {
                SpicesAddScreen(navController = navController, snackbarHost = snackbarHostState, spiceViewModel = spiceViewModel)
            }

            composable(
                route = ConstHelper.RouteNames.SpicesDetail.path,
                arguments = listOf(navArgument("spiceId") { type = NavType.StringType })
            ) { backStackEntry ->
                val spiceId = backStackEntry.arguments?.getString("spiceId") ?: ""
                SpicesDetailScreen(navController = navController, snackbarHost = snackbarHostState, spiceViewModel = spiceViewModel, spiceId = spiceId)
            }

            composable(
                route = ConstHelper.RouteNames.SpicesEdit.path,
                arguments = listOf(navArgument("spiceId") { type = NavType.StringType })
            ) { backStackEntry ->
                val spiceId = backStackEntry.arguments?.getString("spiceId") ?: ""
                SpicesEditScreen(navController = navController, snackbarHost = snackbarHostState, spiceViewModel = spiceViewModel, spiceId = spiceId)
            }
        }
    }
}