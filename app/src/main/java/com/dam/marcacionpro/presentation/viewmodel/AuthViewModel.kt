package com.dam.marcacionpro.presentation.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dam.marcacionpro.data.remote.LoginRequest
import com.dam.marcacionpro.data.remote.LoginResponse
import com.dam.marcacionpro.data.remote.RetrofitClient
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {

    val loginResult = MutableLiveData<LoginResponse?>()
    val error = MutableLiveData<String>()
    val cargando = MutableLiveData<Boolean>()

    fun login(usuario: String, clave: String) {
        cargando.value = true
        viewModelScope.launch {
            try {
                val request = LoginRequest(usuario.trim(), clave.trim())
                val response = RetrofitClient.apiService.login(request)
                if (response.isSuccessful) {
                    loginResult.postValue(response.body())
                } else {
                    error.postValue("Credenciales incorrectas")
                }
            } catch (e: Exception) {
                error.postValue("Error de conexión: ${e.message}")
            } finally {
                cargando.postValue(false)
            }
        }
    }
}
