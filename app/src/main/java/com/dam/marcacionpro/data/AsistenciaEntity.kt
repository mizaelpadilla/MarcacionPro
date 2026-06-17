package com.dam.marcacionpro.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "asistencias")
data class AsistenciaEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val tipoMarcacion: String,
    val fechaHora: String,
    val estado: String
)