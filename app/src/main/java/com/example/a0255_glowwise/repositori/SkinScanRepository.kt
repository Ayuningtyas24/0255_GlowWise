package com.example.a0255_glowwise.repositori

import com.example.a0255_glowwise.apiservice.ApiService
import com.example.a0255_glowwise.modeldata.SkinScanItem
import com.example.a0255_glowwise.modeldata.SkinScanNoteRequest
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File

class SkinScanRepository(private val apiService: ApiService) {

    suspend fun getMyScans(masalah: String? = null): Result<List<SkinScanItem>> {
        return try {
            val response = apiService.getMyScans(masalah)
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(response.body()?.data ?: emptyList())
            } else {
                Result.failure(Exception(response.body()?.message ?: "Gagal mengambil riwayat scan"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun uploadSkinScan(imageFile: File, catatanKeluhan: String?): Result<SkinScanItem> {
        return try {
            val reqFile = imageFile.asRequestBody("image/jpeg".toMediaTypeOrNull())
            val fotoPart = MultipartBody.Part.createFormData("foto", imageFile.name, reqFile)
            val catatanPart = catatanKeluhan?.takeIf { it.isNotBlank() }
                ?.toRequestBody("text/plain".toMediaTypeOrNull())

            val response = apiService.createSkinScan(fotoPart, catatanPart)
            val data = response.body()?.data
            if (response.isSuccessful && response.body()?.success == true && data != null) {
                Result.success(data)
            } else {
                Result.failure(Exception(response.body()?.message ?: "Gagal menganalisis foto wajah"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updateScanNote(id: Int, catatan: String): Result<String> {
        return try {
            val response = apiService.updateScanNote(id, SkinScanNoteRequest(catatan))
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(response.body()?.message ?: "Catatan scan diperbarui")
            } else {
                Result.failure(Exception(response.body()?.message ?: "Gagal memperbarui catatan"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun deleteSkinScan(id: Int): Result<String> {
        return try {
            val response = apiService.deleteSkinScan(id)
            if (response.isSuccessful && response.body()?.success == true) {
                Result.success(response.body()?.message ?: "Riwayat scan berhasil dihapus")
            } else {
                Result.failure(Exception(response.body()?.message ?: "Gagal menghapus riwayat scan"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
