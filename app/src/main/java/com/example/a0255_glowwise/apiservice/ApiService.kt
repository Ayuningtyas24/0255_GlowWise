package com.example.a0255_glowwise.apiservice

import com.example.a0255_glowwise.modeldata.AuthResponse
import com.example.a0255_glowwise.modeldata.LoginRequest
import com.example.a0255_glowwise.modeldata.RefreshRequest
import com.example.a0255_glowwise.modeldata.RegisterRequest
import com.example.a0255_glowwise.modeldata.RegisterResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {

    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<RegisterResponse>

    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): Response<AuthResponse>

    @POST("auth/refresh")
    suspend fun refreshToken(@Body request: RefreshRequest): Response<AuthResponse>
}
