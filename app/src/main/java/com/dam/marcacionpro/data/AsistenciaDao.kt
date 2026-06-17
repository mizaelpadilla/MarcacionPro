package com.dam.marcacionpro.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface AsistenciaDao {

    @Insert
    suspend fun insertarAsistencia(asistencia: AsistenciaEntity)

    @Query("SELECT * FROM asistencias ORDER BY id DESC")
    suspend fun obtenerHistorial(): List<AsistenciaEntity>
}