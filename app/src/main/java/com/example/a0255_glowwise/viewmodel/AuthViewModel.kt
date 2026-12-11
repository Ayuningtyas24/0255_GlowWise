package com.example.a0255_glowwise.viewmodel

import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a0255_glowwise.repositori.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class AuthUiState {
    object Idle : AuthUiState()
    object Loading : AuthUiState()
    data class SuccessLogin(val role: String) : AuthUiState()
    object SuccessRegister : AuthUiState()
    data class Error(val message: String) : AuthUiState()
}

class AuthViewModel(private val authRepository: AuthRepository) : ViewModel() {

    private val _uiState = MutableStateFlow<AuthUiState>(AuthUiState.Idle)
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    fun isLoggedIn(): Boolean = authRepository.isLoggedIn()

    fun getUserRole(): String = authRepository.getUserRole()

    fun getUserNama(): String = authRepository.getUserNama()

    fun login(email: String, password: String) {
        if (email.isBlank() || password.isBlank()) {
            _uiState.value = AuthUiState.Error("Email dan kata sandi wajib diisi")
            return
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            _uiState.value = AuthUiState.Error("Format email tidak valid")
            return
        }

        viewModelScope.launch {
            _uiState.value = AuthUiState.Loading
            try {
                val response = authRepository.login(email.trim(), password)
                if (response.isSuccessful && response.body()?.data != null) {
                    val role = response.body()!!.data!!.user.role
                    _uiState.value = AuthUiState.SuccessLogin(role)
                } else {
                    _uiState.value = AuthUiState.Error("Email atau kata sandi salah")
                }
            } catch (e: Exception) {
                _uiState.value = AuthUiState.Error("Gagal terhubung ke server: ${e.localizedMessage}")
            }
        }
    }

    fun register(nama: String, email: String, password: String, jenisKulit: String?) {
        if (nama.isBlank() || email.isBlank() || password.isBlank()) {
            _uiState.value = AuthUiState.Error("Nama, email, dan kata sandi wajib diisi")
            return
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            _uiState.value = AuthUiState.Error("Format email tidak valid")
            return
        }
        if (password.length < 8) {
            _uiState.value = AuthUiState.Error("Kata sandi minimal 8 karakter")
            return
        }

        viewModelScope.launch {
            _uiState.value = AuthUiState.Loading
            try {
                val response = authRepository.register(nama.trim(), email.trim(), password, jenisKulit)
                if (response.isSuccessful) {
                    _uiState.value = AuthUiState.SuccessRegister
                } else {
                    _uiState.value = AuthUiState.Error("Registrasi gagal, email mungkin sudah terdaftar")
                }
            } catch (e: Exception) {
                _uiState.value = AuthUiState.Error("Gagal terhubung ke server: ${e.localizedMessage}")
            }
        }
    }

    fun logout() {
        authRepository.logout()
        _uiState.value = AuthUiState.Idle
    }

    fun resetState() {
        _uiState.value = AuthUiState.Idle
    }
}
