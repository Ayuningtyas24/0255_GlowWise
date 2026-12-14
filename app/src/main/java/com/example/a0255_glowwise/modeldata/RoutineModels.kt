package com.example.a0255_glowwise.modeldata

data class RoutineItem(
    val id: Int,
    val user_id: Int,
    val product_id: Int,
    val waktu_rutinitas: String,
    val urutan_langkah: Int,
    val hari: String,
    val status_selesai: Boolean = false,
    val nama_produk: String? = null,
    val merk: String? = null,
    val kategori: String? = null,
    val foto_url: String? = null,
    val nama_bahan: String? = null
)

data class RoutineRequest(
    val product_id: Int,
    val waktu_rutinitas: String,
    val urutan_langkah: Int = 1,
    val hari: String = "Setiap Hari"
)

data class RoutineListResponse(
    val success: Boolean,
    val data: List<RoutineItem> = emptyList(),
    val message: String? = null
)

data class RoutineSingleResponse(
    val success: Boolean,
    val message: String? = null,
    val data: RoutineItem? = null
)
