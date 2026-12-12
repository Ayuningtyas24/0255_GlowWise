package com.example.a0255_glowwise.modeldata

data class IngredientItem(
    val id: Int,
    val nama_bahan: String,
    val jenis_kulit_target: String,
    val fungsi_utama: String,
    val waktu_pakai: String,
    val pantangan_kombinasi: String? = null
)

data class IngredientRequest(
    val nama_bahan: String,
    val jenis_kulit_target: String,
    val fungsi_utama: String,
    val waktu_pakai: String,
    val pantangan_kombinasi: String? = null
)

data class IngredientListResponse(
    val success: Boolean,
    val data: List<IngredientItem> = emptyList(),
    val message: String? = null
)

data class IngredientSingleResponse(
    val success: Boolean,
    val message: String? = null,
    val data: IngredientItem? = null
)

data class CheckConflictRequest(
    val ingredient_ids: List<Int>
)

data class ConflictDetail(
    val bahan_1: String,
    val bahan_2: String,
    val peringatan: String
)

data class CheckConflictResponse(
    val success: Boolean,
    val has_conflict: Boolean = false,
    val conflicts: List<ConflictDetail> = emptyList(),
    val message: String? = null
)
