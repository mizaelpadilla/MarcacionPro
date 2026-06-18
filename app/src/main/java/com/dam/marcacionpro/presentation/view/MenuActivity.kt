package com.dam.marcacionpro.presentation.view

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.dam.marcacionpro.R
import com.dam.marcacionpro.presentation.viewmodel.MenuViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MenuActivity : AppCompatActivity() {

    private var contador = 0
    private lateinit var viewModel: MenuViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        viewModel = ViewModelProvider(this)[MenuViewModel::class.java]

        val btnMarcar = findViewById<Button>(R.id.btnMarcar)
        val btnCerrarSesion = findViewById<Button>(R.id.btnCerrarSesion)
        val btnHistorial = findViewById<Button>(R.id.btnHistorial)

        val txtEntrada = findViewById<TextView>(R.id.txtEntrada)
        val txtSalida = findViewById<TextView>(R.id.txtSalida)
        val txtInicioRefri = findViewById<TextView>(R.id.txtInicioRefri)
        val txtFinRefri = findViewById<TextView>(R.id.txtFinRefri)
        val txtFecha = findViewById<TextView>(R.id.txtFecha)
        val txtHoraActual = findViewById<TextView>(R.id.txtHoraActual)
        val txtNombre = findViewById<TextView>(R.id.txtNombre)

        val sharedPref = getSharedPreferences("MarcacionProPrefs", Context.MODE_PRIVATE)
        val nombreUsuario = sharedPref.getString("NOMBRE_USUARIO", "Colaborador")
        txtNombre.text = nombreUsuario

        txtFecha.text = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date())

        val handler = Handler(Looper.getMainLooper())
        val runnable = object : Runnable {
            override fun run() {
                txtHoraActual.text = SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(Date())
                handler.postDelayed(this, 1000)
            }
        }
        handler.post(runnable)

        viewModel.mensaje.observe(this) { msg ->
            Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
        }

        btnMarcar.setOnClickListener {
            val hora = SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(Date())

            when (contador) {
                0 -> {
                    txtEntrada.text = hora
                    viewModel.registrar("Entrada")
                    contador++
                }
                1 -> {
                    txtInicioRefri.text = hora
                    viewModel.registrar("Inicio Refrigerio")
                    contador++
                }
                2 -> {
                    txtFinRefri.text = hora
                    viewModel.registrar("Fin Refrigerio")
                    contador++
                }
                3 -> {
                    txtSalida.text = hora
                    viewModel.registrar("Salida")
                    contador++
                }
                else -> {
                    Toast.makeText(this, "Todas las marcaciones del día ya fueron registradas", Toast.LENGTH_LONG).show()
                }
            }
        }

        btnHistorial.setOnClickListener {
            startActivity(Intent(this, HistorialActivity::class.java))
        }

        btnCerrarSesion.setOnClickListener {
            Toast.makeText(this, "Sesión cerrada", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}