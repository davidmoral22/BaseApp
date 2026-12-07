package com.example.baseapp.adaptadores

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.baseapp.databinding.ElementoZonaBinding
import com.example.baseapp.modelos.ZonaGimnasio

class ZonaAdaptador(
    private val zonas: List<ZonaGimnasio>,
    private val alPulsarZona: (ZonaGimnasio) -> Unit
) : RecyclerView.Adapter<ZonaAdaptador.ZonaViewHolder>() {

    inner class ZonaViewHolder(val binding: ElementoZonaBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ZonaViewHolder {
        val inflador = LayoutInflater.from(parent.context)
        val binding = ElementoZonaBinding.inflate(inflador, parent, false)
        return ZonaViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ZonaViewHolder, position: Int) {
        val zona = zonas[position]
        holder.binding.textoNombreZona.text = zona.nombre
        holder.binding.textoAforoZona.text = "Aforo max: ${zona.aforoMaximo}"
        holder.binding.root.setOnClickListener { alPulsarZona(zona) }
    }

    override fun getItemCount(): Int = zonas.size
}