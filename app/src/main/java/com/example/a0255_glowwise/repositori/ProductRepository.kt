package com.example.a0255_glowwise.repositori

import com.example.a0255_glowwise.apiservice.ApiService
import com.example.a0255_glowwise.modeldata.ProductItem
import com.example.a0255_glowwise.modeldata.ProductRequest

class ProductRepository(private val apiService: ApiService) {

    suspend fun getProducts(
        search: String? = null,
        kategori: String? = null,
        jenisKulit: String? = null
    ): Result<List<ProductItem>> {
        return try {
            val response = apiService.getProducts(search, kategori, jenisKulit)
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(response.body()?.data ?: emptyList())
            } else {
                Result.failure(Exception(response.body()?.message ?: "Gagal mengambil katalog produk"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getProductById(id: Int): Result<ProductItem> {
        return try {
            val response = apiService.getProductById(id)
            val data = response.body()?.data
            if (response.isSuccessful && response.body()?.success == true && data != null) {
                Result.success(data)
            } else {
                Result.failure(Exception(response.body()?.message ?: "Produk tidak ditemukan"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun createProduct(request: ProductRequest): Result<String> {
        return try {
            val response = apiService.createProduct(request)
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(response.body()?.message ?: "Produk berhasil ditambahkan")
            } else {
                Result.failure(Exception(response.body()?.message ?: "Gagal menambahkan produk"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updateProduct(id: Int, request: ProductRequest): Result<String> {
        return try {
            val response = apiService.updateProduct(id, request)
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(response.body()?.message ?: "Produk berhasil diperbarui")
            } else {
                Result.failure(Exception(response.body()?.message ?: "Gagal memperbarui produk"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun deleteProduct(id: Int): Result<String> {
        return try {
            val response = apiService.deleteProduct(id)
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(response.body()?.message ?: "Produk berhasil dihapus")
            } else {
                Result.failure(Exception(response.body()?.message ?: "Gagal menghapus produk"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
