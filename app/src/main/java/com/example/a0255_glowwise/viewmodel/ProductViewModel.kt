package com.example.a0255_glowwise.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a0255_glowwise.modeldata.ProductItem
import com.example.a0255_glowwise.modeldata.ProductRequest
import com.example.a0255_glowwise.repositori.ProductRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class ProductUiState {
    object Idle : ProductUiState()
    object Loading : ProductUiState()
    data class Success(val message: String) : ProductUiState()
    data class Error(val message: String) : ProductUiState()
}

class ProductViewModel(private val repository: ProductRepository) : ViewModel() {

    private val _products = MutableStateFlow<List<ProductItem>>(emptyList())
    val products: StateFlow<List<ProductItem>> = _products.asStateFlow()

    private val _uiState = MutableStateFlow<ProductUiState>(ProductUiState.Idle)
    val uiState: StateFlow<ProductUiState> = _uiState.asStateFlow()

    fun loadProducts(search: String? = null, kategori: String? = null) {
        viewModelScope.launch {
            _uiState.value = ProductUiState.Loading
            val query = if (search.isNullOrBlank()) null else search.trim()
            val kat = if (kategori.isNullOrBlank() || kategori == "Semua") null else kategori
            repository.getProducts(search = query, kategori = kat).onSuccess { list ->
                _products.value = list
                _uiState.value = ProductUiState.Idle
            }.onFailure { error ->
                _uiState.value = ProductUiState.Error(error.message ?: "Gagal memuat katalog produk")
            }
        }
    }

    fun createProduct(
        namaProduk: String,
        merk: String,
        kategori: String,
        fotoUrl: String,
        ingredientId: Int?
    ) {
        if (namaProduk.isBlank() || merk.isBlank() || kategori.isBlank()) {
            _uiState.value = ProductUiState.Error("Nama produk, merk, dan kategori wajib diisi")
            return
        }

        viewModelScope.launch {
            _uiState.value = ProductUiState.Loading
            val request = ProductRequest(
                ingredient_id = ingredientId,
                nama_produk = namaProduk.trim(),
                merk = merk.trim(),
                kategori = kategori.trim(),
                foto_url = if (fotoUrl.isBlank()) null else fotoUrl.trim()
            )
            repository.createProduct(request).onSuccess { msg ->
                _uiState.value = ProductUiState.Success(msg)
                loadProducts()
            }.onFailure { error ->
                _uiState.value = ProductUiState.Error(error.message ?: "Gagal menambah produk")
            }
        }
    }

    fun updateProduct(
        id: Int,
        namaProduk: String,
        merk: String,
        kategori: String,
        fotoUrl: String,
        ingredientId: Int?
    ) {
        if (namaProduk.isBlank() || merk.isBlank() || kategori.isBlank()) {
            _uiState.value = ProductUiState.Error("Nama produk, merk, dan kategori wajib diisi")
            return
        }

        viewModelScope.launch {
            _uiState.value = ProductUiState.Loading
            val request = ProductRequest(
                ingredient_id = ingredientId,
                nama_produk = namaProduk.trim(),
                merk = merk.trim(),
                kategori = kategori.trim(),
                foto_url = if (fotoUrl.isBlank()) null else fotoUrl.trim()
            )
            repository.updateProduct(id, request).onSuccess { msg ->
                _uiState.value = ProductUiState.Success(msg)
                loadProducts()
            }.onFailure { error ->
                _uiState.value = ProductUiState.Error(error.message ?: "Gagal memperbarui produk")
            }
        }
    }

    fun deleteProduct(id: Int) {
        viewModelScope.launch {
            _uiState.value = ProductUiState.Loading
            repository.deleteProduct(id).onSuccess { msg ->
                _uiState.value = ProductUiState.Success(msg)
                loadProducts()
            }.onFailure { error ->
                _uiState.value = ProductUiState.Error(error.message ?: "Gagal menghapus produk")
            }
        }
    }
}
