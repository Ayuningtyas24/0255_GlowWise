package com.example.a0255_glowwise.modeldata

data class SkinScanItem(
    val id: Int,
    val user_id: Int,
    val foto_url: String? = null,
    val jenis_kulit_terdeteksi: String? = null,
    val skor_minyak: Double? = null,
    val skor_spots: Double? = null,
    val skor_dark_circles: Double? = null,
    val skor_firmness: Double? = null,
    val skor_jerawat: Int? = null,
    val catatan_keluhan: String? = null,
    val created_at: String? = null
)

data class SkinScanNoteRequest(
    val catatan_keluhan: String
)

data class SkinScanListResponse(
    val success: Boolean,
    val data: List<SkinScanItem> = emptyList(),
    val message: String? = null
)

data class SkinScanSingleResponse(
    val success: Boolean,
    val message: String? = null,
    val data: SkinScanItem? = null
)
