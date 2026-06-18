package com.dam.marcacionpro.data.remote

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {

    @POST("api/Auth/login")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>

    @POST("api/Marcaciones")
    suspend fun registrarMarcacion(@Body request: MarcacionRequest): Response<Unit>
}
