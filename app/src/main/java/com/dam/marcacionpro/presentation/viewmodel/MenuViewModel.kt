package com.dam.marcacionpro.presentation.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.dam.marcacionpro.data.AppDatabase
import com.dam.marcacionpro.data.AsistenciaEntity
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MenuViewModel(application: Application) : AndroidViewModel(application) {

    val mensaje = MutableLiveData<String>()

    private val dao = AppDatabase.getDatabase(application).asistenciaDao()

    fun registrar(tipo: String) {
        val fecha = SimpleDateFormat(
            "dd/MM/yyyy HH:mm",
            Locale.getDefault()
        ).format(Date())

        val asistencia = AsistenciaEntity(
            tipoMarcacion = tipo,
            fechaHora = fecha,
            estado = "A TIEMPO"
        )

        // 🟢 Abrimos un hilo secundario exclusivo del ViewModel para no congelar la UI
        viewModelScope.launch {
            dao.insertarAsistencia(asistencia)
            mensaje.postValue("$tipo registrado")
        }
    }
}