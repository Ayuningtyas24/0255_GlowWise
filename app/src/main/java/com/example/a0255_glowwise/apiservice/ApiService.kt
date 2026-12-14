package com.example.a0255_glowwise.apiservice

import com.example.a0255_glowwise.modeldata.AuthResponse
import com.example.a0255_glowwise.modeldata.CheckConflictRequest
import com.example.a0255_glowwise.modeldata.CheckConflictResponse
import com.example.a0255_glowwise.modeldata.IngredientListResponse
import com.example.a0255_glowwise.modeldata.IngredientRequest
import com.example.a0255_glowwise.modeldata.IngredientSingleResponse
import com.example.a0255_glowwise.modeldata.LoginRequest
import com.example.a0255_glowwise.modeldata.ProductListResponse
import com.example.a0255_glowwise.modeldata.ProductRequest
import com.example.a0255_glowwise.modeldata.ProductSingleResponse
import com.example.a0255_glowwise.modeldata.RefreshRequest
import com.example.a0255_glowwise.modeldata.RegisterRequest
import com.example.a0255_glowwise.modeldata.RegisterResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {

    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<RegisterResponse>

    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): Response<AuthResponse>

    @POST("auth/refresh")
    suspend fun refreshToken(@Body request: RefreshRequest): Response<AuthResponse>

    // SF-03: Bahan Aktif & Conflict Checker
    @GET("ingredients")
    suspend fun getIngredients(
        @Query("search") search: String? = null,
        @Query("jenis_kulit") jenisKulit: String? = null
    ): Response<IngredientListResponse>

    @POST("ingredients")
    suspend fun createIngredient(@Body request: IngredientRequest): Response<IngredientSingleResponse>

    @PUT("ingredients/{id}")
    suspend fun updateIngredient(
        @Path("id") id: Int,
        @Body request: IngredientRequest
    ): Response<IngredientSingleResponse>

    @DELETE("ingredients/{id}")
    suspend fun deleteIngredient(@Path("id") id: Int): Response<IngredientSingleResponse>

    @POST("ingredients/check-conflict")
    suspend fun checkConflict(@Body request: CheckConflictRequest): Response<CheckConflictResponse>

    // SF-04: Katalog Produk Skincare
    @GET("products")
    suspend fun getProducts(
        @Query("search") search: String? = null,
        @Query("kategori") kategori: String? = null,
        @Query("jenis_kulit") jenisKulit: String? = null
    ): Response<ProductListResponse>

    @GET("products/{id}")
    suspend fun getProductById(@Path("id") id: Int): Response<ProductSingleResponse>

    @POST("products")
    suspend fun createProduct(@Body request: ProductRequest): Response<ProductSingleResponse>

    @PUT("products/{id}")
    suspend fun updateProduct(
        @Path("id") id: Int,
        @Body request: ProductRequest
    ): Response<ProductSingleResponse>

    @DELETE("products/{id}")
    suspend fun deleteProduct(@Path("id") id: Int): Response<ProductSingleResponse>
}
