package com.example.a0255_glowwise.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a0255_glowwise.modeldata.RoutineItem
import com.example.a0255_glowwise.modeldata.RoutineRequest
import com.example.a0255_glowwise.repositori.RoutineRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class RoutineUiState {
    object Idle : RoutineUiState()
    object Loading : RoutineUiState()
    data class Success(val message: String) : RoutineUiState()
    data class Error(val message: String) : RoutineUiState()
}

class RoutineViewModel(private val repository: RoutineRepository) : ViewModel() {

    private val _routines = MutableStateFlow<List<RoutineItem>>(emptyList())
    val routines: StateFlow<List<RoutineItem>> = _routines.asStateFlow()

    private val _uiState = MutableStateFlow<RoutineUiState>(RoutineUiState.Idle)
    val uiState: StateFlow<RoutineUiState> = _uiState.asStateFlow()

    fun loadRoutines(waktuRutinitas: String? = null) {
        viewModelScope.launch {
            _uiState.value = RoutineUiState.Loading
            val filter = if (waktuRutinitas.isNullOrBlank() || waktuRutinitas == "Semua") null else waktuRutinitas
            repository.getRoutines(waktuRutinitas = filter).onSuccess { list ->
                _routines.value = list
                _uiState.value = RoutineUiState.Idle
            }.onFailure { error ->
                _uiState.value = RoutineUiState.Error(error.message ?: "Gagal memuat jadwal rutinitas")
            }
        }
    }

    fun createRoutine(
        productId: Int?,
        waktuRutinitas: String,
        urutanLangkah: Int,
        hari: String,
        activeFilter: String
    ) {
        if (productId == null || waktuRutinitas.isBlank()) {
            _uiState.value = RoutineUiState.Error("ID Produk dan waktu rutinitas (AM/PM) wajib diisi")
            return
        }

        viewModelScope.launch {
            _uiState.value = RoutineUiState.Loading
            val request = RoutineRequest(
                product_id = productId,
                waktu_rutinitas = waktuRutinitas.trim().uppercase(),
                urutan_langkah = urutanLangkah,
                hari = if (hari.isBlank()) "Setiap Hari" else hari.trim()
            )
            repository.createRoutine(request).onSuccess { msg ->
                _uiState.value = RoutineUiState.Success(msg)
                loadRoutines(activeFilter)
            }.onFailure { error ->
                _uiState.value = RoutineUiState.Error(error.message ?: "Gagal menambah jadwal rutinitas")
            }
        }
    }

    fun toggleRoutineStatus(id: Int, activeFilter: String) {
        viewModelScope.launch {
            repository.toggleRoutineStatus(id).onSuccess {
                loadRoutines(activeFilter)
            }.onFailure { error ->
                _uiState.value = RoutineUiState.Error(error.message ?: "Gagal memperbarui status")
            }
        }
    }

    fun deleteRoutine(id: Int, activeFilter: String) {
        viewModelScope.launch {
            _uiState.value = RoutineUiState.Loading
            repository.deleteRoutine(id).onSuccess { msg ->
                _uiState.value = RoutineUiState.Success(msg)
                loadRoutines(activeFilter)
            }.onFailure { error ->
                _uiState.value = RoutineUiState.Error(error.message ?: "Gagal menghapus jadwal")
            }
        }
    }
}
