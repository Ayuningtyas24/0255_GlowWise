package com.example.a0255_glowwise

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.a0255_glowwise.apiservice.RetrofitClient
import com.example.a0255_glowwise.repositori.AuthRepository
import com.example.a0255_glowwise.repositori.IngredientRepository
import com.example.a0255_glowwise.repositori.ProductRepository
import com.example.a0255_glowwise.repositori.TokenManager
import com.example.a0255_glowwise.ui.theme._0255_GlowWiseTheme
import com.example.a0255_glowwise.uicontroller.PetaNavigasi
import com.example.a0255_glowwise.viewmodel.AuthViewModel
import com.example.a0255_glowwise.viewmodel.IngredientViewModel
import com.example.a0255_glowwise.viewmodel.ProductViewModel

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

        setContent {
            _0255_GlowWiseTheme {
                PetaNavigasi(
                    authViewModel = authViewModel,
                    ingredientViewModel = ingredientViewModel,
                    productViewModel = productViewModel
                )
            }
        }
    }
}
