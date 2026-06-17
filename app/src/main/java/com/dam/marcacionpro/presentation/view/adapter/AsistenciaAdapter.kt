package com.dam.marcacionpro.presentation.view.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.dam.marcacionpro.R
import com.dam.marcacionpro.data.AsistenciaEntity

class AsistenciaAdapter(private val lista: List<AsistenciaEntity>) :
    RecyclerView.Adapter<AsistenciaAdapter.AsistenciaViewHolder>() {

    class AsistenciaViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val txtTipo: TextView = view.findViewById(R.id.txtTipo)
        val txtFecha: TextView = view.findViewById(R.id.txtFecha)
        val txtEstado: TextView = view.findViewById(R.id.txtEstado)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AsistenciaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_asistencia, parent, false)
        return AsistenciaViewHolder(view)
    }

    override fun onBindViewHolder(holder: AsistenciaViewHolder, position: Int) {
        val asistencia = lista[position]
        holder.txtTipo.text = asistencia.tipoMarcacion
        holder.txtFecha.text = asistencia.fechaHora
        holder.txtEstado.text = asistencia.estado
    }

    override fun getItemCount(): Int = lista.size
}
