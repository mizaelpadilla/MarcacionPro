package com.dam.marcacionpro.presentation.view

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.dam.marcacionpro.R
import com.dam.marcacionpro.presentation.viewmodel.AuthViewModel

class MainActivity : AppCompatActivity() {

    private val viewModel: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val edtCorreo = findViewById<EditText>(R.id.edtCorreo)
        val edtPassword = findViewById<EditText>(R.id.edtPassword)
        val btnIngresar = findViewById<Button>(R.id.btnIngresar)

        viewModel.loginResult.observe(this) { response ->
            if (response != null) {
                // Guardar ID de usuario/empleado para las marcaciones
                val sharedPref = getSharedPreferences("MarcacionProPrefs", Context.MODE_PRIVATE)
                with(sharedPref.edit()) {
                    putInt("ID_EMPLEADO", response.idUsuario)
                    putString("NOMBRE_USUARIO", response.usuarioNombre)
                    apply()
                }

                Toast.makeText(this, "Bienvenido ${response.usuarioNombre}", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, MenuActivity::class.java))
                finish()
            }
        }

        viewModel.error.observe(this) { msg ->
            Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
        }

        btnIngresar.setOnClickListener {
            val user = edtCorreo.text.toString()
            val pass = edtPassword.text.toString()

            if (user.isNotEmpty() && pass.isNotEmpty()) {
                viewModel.login(user, pass)
            } else {
                Toast.makeText(this, "Complete los campos", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
