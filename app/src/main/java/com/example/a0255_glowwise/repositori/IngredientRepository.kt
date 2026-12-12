package com.example.a0255_glowwise.repositori

import com.example.a0255_glowwise.apiservice.ApiService
import com.example.a0255_glowwise.modeldata.CheckConflictRequest
import com.example.a0255_glowwise.modeldata.CheckConflictResponse
import com.example.a0255_glowwise.modeldata.IngredientItem
import com.example.a0255_glowwise.modeldata.IngredientRequest

class IngredientRepository(private val apiService: ApiService) {

    suspend fun getIngredients(search: String? = null, jenisKulit: String? = null): Result<List<IngredientItem>> {
        return try {
            val response = apiService.getIngredients(search, jenisKulit)
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(response.body()?.data ?: emptyList())
            } else {
                Result.failure(Exception(response.body()?.message ?: "Gagal mengambil data bahan aktif"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun createIngredient(request: IngredientRequest): Result<String> {
        return try {
            val response = apiService.createIngredient(request)
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(response.body()?.message ?: "Bahan aktif berhasil ditambahkan")
            } else {
                Result.failure(Exception(response.body()?.message ?: "Gagal menambahkan bahan aktif"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updateIngredient(id: Int, request: IngredientRequest): Result<String> {
        return try {
            val response = apiService.updateIngredient(id, request)
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(response.body()?.message ?: "Bahan aktif berhasil diperbarui")
            } else {
                Result.failure(Exception(response.body()?.message ?: "Gagal memperbarui bahan aktif"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun deleteIngredient(id: Int): Result<String> {
        return try {
            val response = apiService.deleteIngredient(id)
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(response.body()?.message ?: "Bahan aktif berhasil dihapus")
            } else {
                Result.failure(Exception(response.body()?.message ?: "Gagal menghapus bahan aktif"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun checkConflict(ingredientIds: List<Int>): Result<CheckConflictResponse> {
        return try {
            val response = apiService.checkConflict(CheckConflictRequest(ingredientIds))
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception(response.body()?.message ?: "Gagal memeriksa konflik bahan aktif"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
