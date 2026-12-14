package com.example.a0255_glowwise.repositori

import com.example.a0255_glowwise.apiservice.ApiService
import com.example.a0255_glowwise.modeldata.RoutineItem
import com.example.a0255_glowwise.modeldata.RoutineRequest

class RoutineRepository(private val apiService: ApiService) {

    suspend fun getRoutines(
        waktuRutinitas: String? = null,
        hari: String? = null
    ): Result<List<RoutineItem>> {
        return try {
            val response = apiService.getRoutines(waktuRutinitas, hari)
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(response.body()?.data ?: emptyList())
            } else {
                Result.failure(Exception(response.body()?.message ?: "Gagal mengambil jadwal rutinitas"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun createRoutine(request: RoutineRequest): Result<String> {
        return try {
            val response = apiService.createRoutine(request)
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(response.body()?.message ?: "Jadwal rutinitas berhasil ditambahkan")
            } else {
                Result.failure(Exception(response.body()?.message ?: "Gagal menambahkan jadwal rutinitas"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun toggleRoutineStatus(id: Int): Result<String> {
        return try {
            val response = apiService.toggleRoutineStatus(id)
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(response.body()?.message ?: "Status rutinitas diperbarui")
            } else {
                Result.failure(Exception(response.body()?.message ?: "Gagal memperbarui status rutinitas"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun deleteRoutine(id: Int): Result<String> {
        return try {
            val response = apiService.deleteRoutine(id)
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(response.body()?.message ?: "Jadwal rutinitas berhasil dihapus")
            } else {
                Result.failure(Exception(response.body()?.message ?: "Gagal menghapus jadwal rutinitas"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
