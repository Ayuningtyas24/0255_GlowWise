package com.example.a0255_glowwise.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a0255_glowwise.modeldata.SkinScanItem
import com.example.a0255_glowwise.repositori.SkinScanRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.File

sealed class SkinScanUiState {
    object Idle : SkinScanUiState()
    object Loading : SkinScanUiState()
    data class Success(val message: String) : SkinScanUiState()
    data class Error(val message: String) : SkinScanUiState()
}

class SkinScanViewModel(private val repository: SkinScanRepository) : ViewModel() {

    private val _scans = MutableStateFlow<List<SkinScanItem>>(emptyList())
    val scans: StateFlow<List<SkinScanItem>> = _scans.asStateFlow()

    private val _uiState = MutableStateFlow<SkinScanUiState>(SkinScanUiState.Idle)
    val uiState: StateFlow<SkinScanUiState> = _uiState.asStateFlow()

    fun loadScans(masalah: String? = null) {
        viewModelScope.launch {
            _uiState.value = SkinScanUiState.Loading
            val query = if (masalah.isNullOrBlank()) null else masalah.trim()
            repository.getMyScans(query).onSuccess { list ->
                _scans.value = list
                _uiState.value = SkinScanUiState.Idle
            }.onFailure { error ->
                _uiState.value = SkinScanUiState.Error(error.message ?: "Gagal memuat riwayat scan")
            }
        }
    }

    fun uploadScan(imageFile: File, catatanKeluhan: String?) {
        viewModelScope.launch {
            _uiState.value = SkinScanUiState.Loading
            repository.uploadSkinScan(imageFile, catatanKeluhan).onSuccess { item ->
                _uiState.value = SkinScanUiState.Success("Scan selesai! Jenis kulit: ${item.jenis_kulit_terdeteksi}")
                loadScans()
            }.onFailure { error ->
                _uiState.value = SkinScanUiState.Error(error.message ?: "Gagal mengunggah foto scan")
            }
        }
    }

    fun deleteScan(id: Int) {
        viewModelScope.launch {
            _uiState.value = SkinScanUiState.Loading
            repository.deleteSkinScan(id).onSuccess { msg ->
                _uiState.value = SkinScanUiState.Success(msg)
                loadScans()
            }.onFailure { error ->
                _uiState.value = SkinScanUiState.Error(error.message ?: "Gagal menghapus riwayat scan")
            }
        }
    }
}
