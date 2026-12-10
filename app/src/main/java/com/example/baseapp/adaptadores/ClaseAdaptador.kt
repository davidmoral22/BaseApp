package com.example.baseapp.adaptadores

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.baseapp.databinding.ElementoClaseBinding
import com.example.baseapp.modelos.ClaseGimnasio

class ClaseAdaptador(
    private val listaClases: MutableList<ClaseGimnasio>,
    private val alPulsarEditar: (ClaseGimnasio, Int) -> Unit,
    private val alPulsarBorrar: (ClaseGimnasio, Int) -> Unit
) : RecyclerView.Adapter<ClaseAdaptador.ClaseViewHolder>() {

    inner class ClaseViewHolder(val binding: ElementoClaseBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ClaseViewHolder {
        val inflador = LayoutInflater.from(parent.context)
        val binding = ElementoClaseBinding.inflate(inflador, parent, false)
        return ClaseViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ClaseViewHolder, position: Int) {
        val clase = listaClases[position]
        val url = clase.urlImagen?.trim()

        if (!url.isNullOrEmpty()) {
            holder.binding.imagenClase.load(url) {
                placeholder(clase.recursoImagen)
                error(clase.recursoImagen)
            }
        } else {
            holder.binding.imagenClase.setImageResource(clase.recursoImagen)
        }

        holder.binding.textoNombreClase.text = clase.nombre
        holder.binding.textoDetalleClase.text =
            "${clase.monitor} · ${clase.duracionMinutos} min · ${clase.zona}"

        holder.binding.botonEditarClase.setOnClickListener {
            val pos = holder.bindingAdapterPosition
            if (pos != RecyclerView.NO_POSITION) {
                alPulsarEditar(listaClases[pos], pos)
            }
        }

        holder.binding.botonBorrarClase.setOnClickListener {
            val pos = holder.bindingAdapterPosition
            if (pos != RecyclerView.NO_POSITION) {
                alPulsarBorrar(listaClases[pos], pos)
            }
        }
    }

    override fun getItemCount(): Int = listaClases.size

    fun anadirElemento(clase: ClaseGimnasio) {
        listaClases.add(clase)
        notifyItemInserted(listaClases.size - 1)
    }

    fun actualizarElemento(clase: ClaseGimnasio, posicion: Int) {
        if (posicion in listaClases.indices) {
            listaClases[posicion] = clase
            notifyItemChanged(posicion)
        }
    }

    fun eliminarElemento(posicion: Int) {
        if (posicion in listaClases.indices) {
            listaClases.removeAt(posicion)
            notifyItemRemoved(posicion)
        }
    }
}