package com.example.a0255_glowwise.repositori

import com.example.a0255_glowwise.apiservice.ApiService
import com.example.a0255_glowwise.modeldata.AuthResponse
import com.example.a0255_glowwise.modeldata.LoginRequest
import com.example.a0255_glowwise.modeldata.RegisterRequest
import com.example.a0255_glowwise.modeldata.RegisterResponse
import retrofit2.Response

class AuthRepository(
    private val apiService: ApiService,
    private val tokenManager: TokenManager
) {
    suspend fun login(email: String, password: String): Response<AuthResponse> {
        val response = apiService.login(LoginRequest(email, password))
        if (response.isSuccessful && response.body()?.data != null) {
            val authData = response.body()!!.data!!
            tokenManager.saveSession(
                accessToken = authData.accessToken,
                refreshToken = authData.refreshToken,
                role = authData.user.role,
                nama = authData.user.nama
            )
        }
        return response
    }

    suspend fun register(
        nama: String,
        email: String,
        password: String,
        jenisKulit: String?
    ): Response<RegisterResponse> {
        return apiService.register(RegisterRequest(nama, email, password, jenisKulit))
    }

    fun logout() {
        tokenManager.clearSession()
    }

    fun isLoggedIn(): Boolean = tokenManager.isLoggedIn()

    fun getUserRole(): String = tokenManager.getUserRole()

    fun getUserNama(): String = tokenManager.getUserNama()
}
