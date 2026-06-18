package com.dam.marcacionpro.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface AsistenciaDao {

    @Insert
    suspend fun insertarAsistencia(asistencia: AsistenciaEntity)

    @Query("SELECT * FROM asistencias ORDER BY id DESC")
    suspend fun obtenerHistorial(): List<AsistenciaEntity>

    @Query("SELECT * FROM asistencias WHERE sincronizado = 0")
    suspend fun obtenerPendientes(): List<AsistenciaEntity>

    @Update
    suspend fun actualizarAsistencia(asistencia: AsistenciaEntity)
}
