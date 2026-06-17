package com.dam.marcacionpro.presentation.view

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.dam.marcacionpro.R
import com.dam.marcacionpro.presentation.view.adapter.AsistenciaAdapter
import com.dam.marcacionpro.presentation.viewmodel.HistorialViewModel

class HistorialActivity : AppCompatActivity() {

    private lateinit var viewModel: HistorialViewModel
    private lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_historial)

        // 🟢 ID Sincronizado: Apunta exactamente a R.id.recycler de tu XML
        recyclerView = findViewById(R.id.recycler)
        recyclerView.layoutManager = LinearLayoutManager(this)

        viewModel = ViewModelProvider(this)[HistorialViewModel::class.java]

        viewModel.listaAsistencias.observe(this) { lista ->
            if (lista != null && lista.isNotEmpty()) {
                val adapter = AsistenciaAdapter(lista)
                recyclerView.adapter = adapter
            } else {
                Toast.makeText(this, "No hay registros de marcación disponibles", Toast.LENGTH_SHORT).show()
            }
        }
    }
}