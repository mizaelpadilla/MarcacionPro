package com.dam.marcacionpro.data.remote

import com.google.gson.annotations.SerializedName

data class LoginRequest(
    val usuario: String,
    val clave: String
)

data class LoginResponse(
    val idUsuario: Int,
    val usuarioNombre: String,
    val rol: String
)

data class MarcacionRequest(
    @SerializedName("idEmpleado") val idEmpleado: Int,
    @SerializedName("fechaHora") val fechaHora: String,
    @SerializedName("tipoMarcacion") val tipoMarcacion: String,
    @SerializedName("latitud") val latitud: Double,
    @SerializedName("longitud") val longitud: Double
)
