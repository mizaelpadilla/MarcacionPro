package com.dam.marcacionpro.presentation.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.dam.marcacionpro.data.AppDatabase
import com.dam.marcacionpro.data.AsistenciaEntity
import kotlinx.coroutines.launch

class HistorialViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = AppDatabase.getDatabase(application).asistenciaDao()
    val listaAsistencias = MutableLiveData<List<AsistenciaEntity>>()

    init {
        cargarHistorial()
    }

    private fun cargarHistorial() {
        viewModelScope.launch {
            val lista = dao.obtenerHistorial()
            listaAsistencias.postValue(lista)
        }
    }
}
