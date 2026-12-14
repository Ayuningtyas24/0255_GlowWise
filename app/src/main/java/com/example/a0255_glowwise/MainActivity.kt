package com.example.a0255_glowwise

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.a0255_glowwise.apiservice.RetrofitClient
import com.example.a0255_glowwise.repositori.AuthRepository
import com.example.a0255_glowwise.repositori.IngredientRepository
import com.example.a0255_glowwise.repositori.ProductRepository
import com.example.a0255_glowwise.repositori.ReviewRepository
import com.example.a0255_glowwise.repositori.RoutineRepository
import com.example.a0255_glowwise.repositori.SkinScanRepository
import com.example.a0255_glowwise.repositori.TokenManager
import com.example.a0255_glowwise.ui.theme._0255_GlowWiseTheme
import com.example.a0255_glowwise.uicontroller.PetaNavigasi
import com.example.a0255_glowwise.viewmodel.AuthViewModel
import com.example.a0255_glowwise.viewmodel.IngredientViewModel
import com.example.a0255_glowwise.viewmodel.ProductViewModel
import com.example.a0255_glowwise.viewmodel.ReviewViewModel
import com.example.a0255_glowwise.viewmodel.RoutineViewModel
import com.example.a0255_glowwise.viewmodel.SkinScanViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val tokenManager = TokenManager(applicationContext)
        val apiService = RetrofitClient.create(tokenManager)
        val authRepository = AuthRepository(apiService, tokenManager)
        val authViewModel = AuthViewModel(authRepository)
        val ingredientRepository = IngredientRepository(apiService)
        val ingredientViewModel = IngredientViewModel(ingredientRepository)
        val productRepository = ProductRepository(apiService)
        val productViewModel = ProductViewModel(productRepository)
        val routineRepository = RoutineRepository(apiService)
        val routineViewModel = RoutineViewModel(routineRepository)
        val reviewRepository = ReviewRepository(apiService)
        val reviewViewModel = ReviewViewModel(reviewRepository)
        val skinScanRepository = SkinScanRepository(apiService)
        val skinScanViewModel = SkinScanViewModel(skinScanRepository)

        setContent {
            _0255_GlowWiseTheme {
                PetaNavigasi(
                    authViewModel = authViewModel,
                    ingredientViewModel = ingredientViewModel,
                    productViewModel = productViewModel,
                    routineViewModel = routineViewModel,
                    reviewViewModel = reviewViewModel,
                    skinScanViewModel = skinScanViewModel
                )
            }
        }
    }
}
