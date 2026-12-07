package com.example.baseapp.fragmentos

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.baseapp.adaptadores.ZonaAdaptador
import com.example.baseapp.databinding.FragmentoZonasBinding
import com.example.baseapp.repositorios.RepositorioGimnasio

class ZonaFragmento : Fragment() {

    private var disenoA: FragmentoZonasBinding? = null
    private val diseno get() = disenoA!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        disenoA = FragmentoZonasBinding.inflate(inflater, container, false)
        return diseno.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        diseno.listaZonasHorizontal.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)

        diseno.listaZonasHorizontal.adapter = ZonaAdaptador(RepositorioGimnasio.zonasGimnasio) { zona ->
            Toast.makeText(
                requireContext(),
                "Zona seleccionada: ${zona.nombre}",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        disenoA = null
    }
}