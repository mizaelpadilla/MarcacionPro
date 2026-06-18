package com.dam.marcacionpro.presentation.viewmodel

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.dam.marcacionpro.data.AppDatabase
import com.dam.marcacionpro.data.AsistenciaEntity
import com.dam.marcacionpro.data.remote.MarcacionRequest
import com.dam.marcacionpro.data.remote.RetrofitClient
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MenuViewModel(application: Application) : AndroidViewModel(application) {

    val mensaje = MutableLiveData<String>()
    private val dao = AppDatabase.getDatabase(application).asistenciaDao()
    private val sharedPref = application.getSharedPreferences("MarcacionProPrefs", Context.MODE_PRIVATE)

    init {
        viewModelScope.launch {
            sincronizarPendientes()
        }
    }

    fun registrar(tipo: String) {
        val idEmpleado = sharedPref.getInt("ID_EMPLEADO", 0)
        val sdfFull = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault())
        val fechaIso = sdfFull.format(Date())

        val asistenciaLocal = AsistenciaEntity(
            idEmpleado = idEmpleado,
            tipoMarcacion = tipo,
            fechaHora = fechaIso,
            sincronizado = false,
            estado = "PENDIENTE"
        )

        viewModelScope.launch {
            // 1. Guardar en SQLite (Room)
            dao.insertarAsistencia(asistenciaLocal)
            mensaje.postValue("$tipo guardado localmente")

            // 2. Intentar sincronizar todos los pendientes
            sincronizarPendientes()
        }
    }

    private suspend fun sincronizarPendientes() {
        val pendientes = dao.obtenerPendientes()
        for (p in pendientes) {
            try {
                val request = MarcacionRequest(
                    idEmpleado = p.idEmpleado,
                    fechaHora = p.fechaHora,
                    tipoMarcacion = p.tipoMarcacion,
                    latitud = p.latitud,
                    longitud = p.longitud
                )
                val response = RetrofitClient.apiService.registrarMarcacion(request)
                if (response.isSuccessful) {
                    val syncEntity = p.copy(sincronizado = true, estado = "SINCRONIZADO")
                    dao.actualizarAsistencia(syncEntity)
                }
            } catch (e: Exception) {
                // Si falla la conexión, se queda como pendiente para la próxima vez
                mensaje.postValue("Error al sincronizar: ${e.message}")
            }
        }
    }
}
