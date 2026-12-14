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
import com.example.a0255_glowwise.modeldata.ReviewListResponse
import com.example.a0255_glowwise.modeldata.ReviewRequest
import com.example.a0255_glowwise.modeldata.ReviewSingleResponse
import com.example.a0255_glowwise.modeldata.RoutineListResponse
import com.example.a0255_glowwise.modeldata.RoutineRequest
import com.example.a0255_glowwise.modeldata.RoutineSingleResponse
import com.example.a0255_glowwise.modeldata.SkinScanListResponse
import com.example.a0255_glowwise.modeldata.SkinScanNoteRequest
import com.example.a0255_glowwise.modeldata.SkinScanSingleResponse
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Part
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

    // SF-05: Jadwal Rutinitas AM/PM
    @GET("routines")
    suspend fun getRoutines(
        @Query("waktu_rutinitas") waktuRutinitas: String? = null,
        @Query("hari") hari: String? = null
    ): Response<RoutineListResponse>

    @POST("routines")
    suspend fun createRoutine(@Body request: RoutineRequest): Response<RoutineSingleResponse>

    @PATCH("routines/{id}/toggle")
    suspend fun toggleRoutineStatus(@Path("id") id: Int): Response<RoutineSingleResponse>

    @DELETE("routines/{id}")
    suspend fun deleteRoutine(@Path("id") id: Int): Response<RoutineSingleResponse>

    // SF-06: Ulasan & Rating Produk
    @GET("reviews/product/{product_id}")
    suspend fun getReviewsByProduct(
        @Path("product_id") productId: Int,
        @Query("jenis_kulit") jenisKulit: String? = null,
        @Query("rating") rating: Int? = null
    ): Response<ReviewListResponse>

    @POST("reviews")
    suspend fun createReview(@Body request: ReviewRequest): Response<ReviewSingleResponse>

    @PUT("reviews/{id}")
    suspend fun updateReview(
        @Path("id") id: Int,
        @Body request: ReviewRequest
    ): Response<ReviewSingleResponse>

    @DELETE("reviews/{id}")
    suspend fun deleteReview(@Path("id") id: Int): Response<ReviewSingleResponse>

    // SF-02: Scan Wajah & Analisis Kulit
    @GET("skin-scan")
    suspend fun getMyScans(
        @Query("masalah") masalah: String? = null
    ): Response<SkinScanListResponse>

    @Multipart
    @POST("skin-scan")
    suspend fun createSkinScan(
        @Part foto: MultipartBody.Part,
        @Part("catatan_keluhan") catatanKeluhan: RequestBody? = null
    ): Response<SkinScanSingleResponse>

    @PUT("skin-scan/{id}")
    suspend fun updateScanNote(
        @Path("id") id: Int,
        @Body request: SkinScanNoteRequest
    ): Response<SkinScanSingleResponse>

    @DELETE("skin-scan/{id}")
    suspend fun deleteSkinScan(@Path("id") id: Int): Response<SkinScanSingleResponse>
}
