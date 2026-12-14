package com.example.a0255_glowwise.repositori

import com.example.a0255_glowwise.apiservice.ApiService
import com.example.a0255_glowwise.modeldata.ReviewListResponse
import com.example.a0255_glowwise.modeldata.ReviewRequest

class ReviewRepository(private val apiService: ApiService) {

    suspend fun getReviewsByProduct(
        productId: Int,
        jenisKulit: String? = null,
        rating: Int? = null
    ): Result<ReviewListResponse> {
        return try {
            val response = apiService.getReviewsByProduct(productId, jenisKulit, rating)
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception(response.body()?.message ?: "Gagal mengambil ulasan produk"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun createReview(request: ReviewRequest): Result<String> {
        return try {
            val response = apiService.createReview(request)
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(response.body()?.message ?: "Ulasan berhasil ditambahkan")
            } else {
                Result.failure(Exception(response.body()?.message ?: "Gagal menambahkan ulasan"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updateReview(id: Int, request: ReviewRequest): Result<String> {
        return try {
            val response = apiService.updateReview(id, request)
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(response.body()?.message ?: "Ulasan berhasil diperbarui")
            } else {
                Result.failure(Exception(response.body()?.message ?: "Gagal memperbarui ulasan"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun deleteReview(id: Int): Result<String> {
        return try {
            val response = apiService.deleteReview(id)
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(response.body()?.message ?: "Ulasan berhasil dihapus")
            } else {
                Result.failure(Exception(response.body()?.message ?: "Gagal menghapus ulasan"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
