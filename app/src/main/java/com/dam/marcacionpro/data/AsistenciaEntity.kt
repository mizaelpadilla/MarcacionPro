package com.dam.marcacionpro.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "asistencias")
data class AsistenciaEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val idEmpleado: Int,
    val tipoMarcacion: String,
    val fechaHora: String,
    val latitud: Double = 0.0,
    val longitud: Double = 0.0,
    val sincronizado: Boolean = false,
    val estado: String = "PENDIENTE"
)
