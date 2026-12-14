package com.example.a0255_glowwise.modeldata

data class ReviewItem(
    val id: Int,
    val user_id: Int,
    val product_id: Int,
    val rating: Int,
    val efek_kulit: String? = null,
    val ulasan: String,
    val nama_pengguna: String? = null,
    val jenis_kulit: String? = null,
    val created_at: String? = null
)

data class ReviewRequest(
    val product_id: Int,
    val rating: Int,
    val efek_kulit: String? = null,
    val ulasan: String
)

data class ReviewListResponse(
    val success: Boolean,
    val avg_rating: Double = 0.0,
    val total_reviews: Int = 0,
    val data: List<ReviewItem> = emptyList(),
    val message: String? = null
)

data class ReviewSingleResponse(
    val success: Boolean,
    val message: String? = null,
    val data: ReviewItem? = null
)
