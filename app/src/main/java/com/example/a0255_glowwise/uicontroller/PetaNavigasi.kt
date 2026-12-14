package com.example.a0255_glowwise.uicontroller

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.a0255_glowwise.uicontroller.route.DestinasiBahan
import com.example.a0255_glowwise.uicontroller.route.DestinasiBeranda
import com.example.a0255_glowwise.uicontroller.route.DestinasiLogin
import com.example.a0255_glowwise.uicontroller.route.DestinasiProduk
import com.example.a0255_glowwise.uicontroller.route.DestinasiRegister
import com.example.a0255_glowwise.uicontroller.route.DestinasiRutinitas
import com.example.a0255_glowwise.uicontroller.route.DestinasiScan
import com.example.a0255_glowwise.uicontroller.route.DestinasiUlasan
import com.example.a0255_glowwise.view.BahanScreen
import com.example.a0255_glowwise.view.BerandaScreen
import com.example.a0255_glowwise.view.LoginScreen
import com.example.a0255_glowwise.view.ProdukScreen
import com.example.a0255_glowwise.view.RegisterScreen
import com.example.a0255_glowwise.view.RutinitasScreen
import com.example.a0255_glowwise.view.ScanScreen
import com.example.a0255_glowwise.view.UlasanScreen
import com.example.a0255_glowwise.viewmodel.AuthViewModel
import com.example.a0255_glowwise.viewmodel.IngredientViewModel
import com.example.a0255_glowwise.viewmodel.ProductViewModel
import com.example.a0255_glowwise.viewmodel.ReviewViewModel
import com.example.a0255_glowwise.viewmodel.RoutineViewModel
import com.example.a0255_glowwise.viewmodel.SkinScanViewModel

@Composable
fun PetaNavigasi(
    authViewModel: AuthViewModel,
    ingredientViewModel: IngredientViewModel,
    productViewModel: ProductViewModel,
    routineViewModel: RoutineViewModel,
    reviewViewModel: ReviewViewModel,
    skinScanViewModel: SkinScanViewModel,
    navController: NavHostController = rememberNavController()
) {
    val startDestination = if (authViewModel.isLoggedIn()) {
        DestinasiBeranda.route
    } else {
        DestinasiLogin.route
    }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(DestinasiLogin.route) {
            LoginScreen(
                viewModel = authViewModel,
                onNavigateToRegister = {
                    navController.navigate(DestinasiRegister.route)
                },
                onLoginSuccess = {
                    navController.navigate(DestinasiBeranda.route) {
                        popUpTo(DestinasiLogin.route) { inclusive = true }
                    }
                }
            )
        }

        composable(DestinasiRegister.route) {
            RegisterScreen(
                viewModel = authViewModel,
                onNavigateToLogin = {
                    navController.popBackStack()
                }
            )
        }

        composable(DestinasiBeranda.route) {
            BerandaScreen(
                namaPengguna = authViewModel.getUserNama(),
                rolePengguna = authViewModel.getUserRole(),
                onNavigateToBahan = {
                    navController.navigate(DestinasiBahan.route)
                },
                onNavigateToProduk = {
                    navController.navigate(DestinasiProduk.route)
                },
                onNavigateToRutinitas = {
                    navController.navigate(DestinasiRutinitas.route)
                },
                onNavigateToUlasan = {
                    navController.navigate(DestinasiUlasan.route)
                },
                onNavigateToScan = {
                    navController.navigate(DestinasiScan.route)
                },
                onLogout = {
                    authViewModel.logout()
                    navController.navigate(DestinasiLogin.route) {
                        popUpTo(DestinasiBeranda.route) { inclusive = true }
                    }
                }
            )
        }

        composable(DestinasiBahan.route) {
            BahanScreen(
                viewModel = ingredientViewModel,
                userRole = authViewModel.getUserRole(),
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(DestinasiProduk.route) {
            ProdukScreen(
                viewModel = productViewModel,
                userRole = authViewModel.getUserRole(),
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(DestinasiRutinitas.route) {
            RutinitasScreen(
                viewModel = routineViewModel,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(DestinasiUlasan.route) {
            UlasanScreen(
                viewModel = reviewViewModel,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(DestinasiScan.route) {
            ScanScreen(
                viewModel = skinScanViewModel,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
