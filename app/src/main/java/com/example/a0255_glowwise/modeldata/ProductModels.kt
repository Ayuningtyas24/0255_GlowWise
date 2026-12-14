package com.example.a0255_glowwise.modeldata

data class ProductItem(
    val id: Int,
    val ingredient_id: Int? = null,
    val nama_produk: String,
    val merk: String,
    val kategori: String,
    val foto_url: String? = null,
    val nama_bahan: String? = null,
    val jenis_kulit_target: String? = null,
    val fungsi_utama: String? = null,
    val pantangan_kombinasi: String? = null,
    val avg_rating: Double? = null,
    val total_reviews: Int? = null
)

data class ProductRequest(
    val ingredient_id: Int? = null,
    val nama_produk: String,
    val merk: String,
    val kategori: String,
    val foto_url: String? = null
)

data class ProductListResponse(
    val success: Boolean,
    val data: List<ProductItem> = emptyList(),
    val message: String? = null
)

data class ProductSingleResponse(
    val success: Boolean,
    val message: String? = null,
    val data: ProductItem? = null
)
