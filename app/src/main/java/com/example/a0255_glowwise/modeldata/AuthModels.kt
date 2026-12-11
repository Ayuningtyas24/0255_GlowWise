package com.example.a0255_glowwise.modeldata

import com.google.gson.annotations.SerializedName

data class LoginRequest(
    val email: String,
    val password: String
)

data class RegisterRequest(
    val nama: String,
    val email: String,
    val password: String,
    @SerializedName("jenis_kulit") val jenisKulit: String? = null
)

data class RefreshRequest(
    @SerializedName("refresh_token") val refreshToken: String
)

data class UserData(
    val id: Int,
    val nama: String,
    val email: String,
    @SerializedName("jenis_kulit") val jenisKulit: String?,
    val role: String
)

data class AuthData(
    @SerializedName("access_token") val accessToken: String,
    @SerializedName("refresh_token") val refreshToken: String,
    val user: UserData
)

data class AuthResponse(
    val success: Boolean,
    val message: String,
    val data: AuthData?
)

data class RegisterResponse(
    val success: Boolean,
    val message: String,
    val data: UserData?
)
