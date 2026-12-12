package com.example.a0255_glowwise.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a0255_glowwise.modeldata.CheckConflictResponse
import com.example.a0255_glowwise.modeldata.IngredientItem
import com.example.a0255_glowwise.modeldata.IngredientRequest
import com.example.a0255_glowwise.repositori.IngredientRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class IngredientUiState {
    object Idle : IngredientUiState()
    object Loading : IngredientUiState()
    data class Success(val message: String) : IngredientUiState()
    data class Error(val message: String) : IngredientUiState()
}

class IngredientViewModel(private val repository: IngredientRepository) : ViewModel() {

    private val _ingredients = MutableStateFlow<List<IngredientItem>>(emptyList())
    val ingredients: StateFlow<List<IngredientItem>> = _ingredients.asStateFlow()

    private val _uiState = MutableStateFlow<IngredientUiState>(IngredientUiState.Idle)
    val uiState: StateFlow<IngredientUiState> = _uiState.asStateFlow()

    private val _conflictResult = MutableStateFlow<CheckConflictResponse?>(null)
    val conflictResult: StateFlow<CheckConflictResponse?> = _conflictResult.asStateFlow()

    fun loadIngredients(search: String? = null) {
        viewModelScope.launch {
            _uiState.value = IngredientUiState.Loading
            val query = if (search.isNullOrBlank()) null else search.trim()
            val result = repository.getIngredients(search = query)
            result.onSuccess { list ->
                _ingredients.value = list
                _uiState.value = IngredientUiState.Idle
            }.onFailure { error ->
                _uiState.value = IngredientUiState.Error(error.message ?: "Gagal memuat bahan aktif")
            }
        }
    }

    fun createIngredient(
        namaBahan: String,
        jenisKulitTarget: String,
        fungsiUtama: String,
        waktuPakai: String,
        pantanganKombinasi: String
    ) {
        if (namaBahan.isBlank() || jenisKulitTarget.isBlank() || fungsiUtama.isBlank() || waktuPakai.isBlank()) {
            _uiState.value = IngredientUiState.Error("Nama bahan, target kulit, fungsi, dan waktu pakai wajib diisi")
            return
        }

        viewModelScope.launch {
            _uiState.value = IngredientUiState.Loading
            val request = IngredientRequest(
                nama_bahan = namaBahan.trim(),
                jenis_kulit_target = jenisKulitTarget.trim(),
                fungsi_utama = fungsiUtama.trim(),
                waktu_pakai = waktuPakai.trim(),
                pantangan_kombinasi = if (pantanganKombinasi.isBlank()) null else pantanganKombinasi.trim()
            )
            repository.createIngredient(request).onSuccess { msg ->
                _uiState.value = IngredientUiState.Success(msg)
                loadIngredients()
            }.onFailure { error ->
                _uiState.value = IngredientUiState.Error(error.message ?: "Gagal menambah bahan aktif")
            }
        }
    }

    fun updateIngredient(
        id: Int,
        namaBahan: String,
        jenisKulitTarget: String,
        fungsiUtama: String,
        waktuPakai: String,
        pantanganKombinasi: String
    ) {
        if (namaBahan.isBlank() || jenisKulitTarget.isBlank() || fungsiUtama.isBlank() || waktuPakai.isBlank()) {
            _uiState.value = IngredientUiState.Error("Nama bahan, target kulit, fungsi, dan waktu pakai wajib diisi")
            return
        }

        viewModelScope.launch {
            _uiState.value = IngredientUiState.Loading
            val request = IngredientRequest(
                nama_bahan = namaBahan.trim(),
                jenis_kulit_target = jenisKulitTarget.trim(),
                fungsi_utama = fungsiUtama.trim(),
                waktu_pakai = waktuPakai.trim(),
                pantangan_kombinasi = if (pantanganKombinasi.isBlank()) null else pantanganKombinasi.trim()
            )
            repository.updateIngredient(id, request).onSuccess { msg ->
                _uiState.value = IngredientUiState.Success(msg)
                loadIngredients()
            }.onFailure { error ->
                _uiState.value = IngredientUiState.Error(error.message ?: "Gagal memperbarui bahan aktif")
            }
        }
    }

    fun deleteIngredient(id: Int) {
        viewModelScope.launch {
            _uiState.value = IngredientUiState.Loading
            repository.deleteIngredient(id).onSuccess { msg ->
                _uiState.value = IngredientUiState.Success(msg)
                loadIngredients()
            }.onFailure { error ->
                _uiState.value = IngredientUiState.Error(error.message ?: "Gagal menghapus bahan aktif")
            }
        }
    }

    fun checkConflict(selectedIds: List<Int>) {
        if (selectedIds.size < 2) {
            _uiState.value = IngredientUiState.Error("Pilih minimal 2 bahan aktif untuk cek konflik")
            return
        }

        viewModelScope.launch {
            _uiState.value = IngredientUiState.Loading
            repository.checkConflict(selectedIds).onSuccess { res ->
                _conflictResult.value = res
                _uiState.value = IngredientUiState.Idle
            }.onFailure { error ->
                _uiState.value = IngredientUiState.Error(error.message ?: "Gagal memeriksa konflik")
            }
        }
    }

    fun clearConflictResult() {
        _conflictResult.value = null
    }

    fun resetState() {
        _uiState.value = IngredientUiState.Idle
    }
}
