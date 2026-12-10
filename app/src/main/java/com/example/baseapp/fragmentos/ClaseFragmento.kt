package com.example.baseapp.fragmentos

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.baseapp.adaptadores.ClaseAdaptador
import com.example.baseapp.controladores.ClaseControlador
import com.example.baseapp.databinding.FragmentoClasesBinding
import com.example.baseapp.dialogos.DialogoBorrarClase
import com.example.baseapp.dialogos.DialogoFormularioClase
import com.example.baseapp.modelos.ClaseGimnasio

class ClaseFragmento : Fragment() {

    private var disenoA: FragmentoClasesBinding? = null
    private val diseno get() = disenoA!!

    private val controlador = ClaseControlador()
    private lateinit var adaptador: ClaseAdaptador

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        disenoA = FragmentoClasesBinding.inflate(inflater, container, false)
        return diseno.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val clasesIniciales = controlador.listarClases()

        adaptador = ClaseAdaptador(
            listaClases = clasesIniciales,
            alPulsarEditar = { clase, posicion ->
                DialogoFormularioClase(clase) { nombre, monitor, duracion, zona, urlImagen, idExistente ->
                    if (idExistente != null) {
                        val claseEditada = ClaseGimnasio(
                            identificador = idExistente,
                            nombre = nombre,
                            monitor = monitor,
                            duracionMinutos = duracion,
                            zona = zona,
                            recursoImagen = clase.recursoImagen,
                            urlImagen = urlImagen
                        )
                        if (controlador.editarClase(claseEditada)) {
                            adaptador.actualizarElemento(claseEditada, posicion)
                        }
                    }
                }.show(parentFragmentManager, "DialogoEditarClase")
            },
            alPulsarBorrar = { clase, posicion ->
                DialogoBorrarClase(clase) { claseABorrar ->
                    if (controlador.borrarClase(claseABorrar.identificador)) {
                        adaptador.eliminarElemento(posicion)
                    }
                }.show(parentFragmentManager, "DialogoBorrarClase")
            }
        )

        diseno.listaClasesVertical.layoutManager = LinearLayoutManager(requireContext())
        diseno.listaClasesVertical.adapter = adaptador

        diseno.botonAnadirClase.setOnClickListener {
            DialogoFormularioClase(null) { nombre, monitor, duracion, zona, urlImagen, _ ->
                val nuevaClase = controlador.crearClase(nombre, monitor, duracion, zona)
                    .copy(urlImagen = urlImagen)
                adaptador.anadirElemento(nuevaClase)
            }.show(parentFragmentManager, "DialogoCrearClase")
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        disenoA = null
    }
}