package com.example.baseapp.dialogos

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import android.widget.Toast
import androidx.fragment.app.DialogFragment
import com.example.baseapp.databinding.DialogoFormularioClaseBinding
import com.example.baseapp.modelos.ClaseGimnasio

class DialogoFormularioClase(
    private val claseExistente: ClaseGimnasio? = null,
    private val alGuardar: (
        nombre: String,
        monitor: String,
        duracion: Int,
        zona: String,
        urlImagen: String?,
        idExistente: Int?
    ) -> Unit
) : DialogFragment() {

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val diseno = DialogoFormularioClaseBinding.inflate(layoutInflater)

        claseExistente?.let { clase ->
            diseno.campoNombreClase.setText(clase.nombre)
            diseno.campoMonitorClase.setText(clase.monitor)
            diseno.campoDuracionClase.setText(clase.duracionMinutos.toString())
            diseno.campoZonaClase.setText(clase.zona)
            diseno.campoUrlImagen.setText(clase.urlImagen.orEmpty())
        }

        val titulo = if (claseExistente == null) "Nueva clase" else "Editar clase"

        return AlertDialog.Builder(requireContext())
            .setTitle(titulo)
            .setView(diseno.root)
            .setPositiveButton("Guardar") { _, _ ->
                val nombre = diseno.campoNombreClase.text.toString().trim()
                val monitor = diseno.campoMonitorClase.text.toString().trim()
                val duracionTexto = diseno.campoDuracionClase.text.toString().trim()
                val zona = diseno.campoZonaClase.text.toString().trim()
                val urlImagen = diseno.campoUrlImagen.text.toString().trim().ifEmpty { null }

                val duracion = duracionTexto.toIntOrNull()
                if (nombre.isEmpty() || monitor.isEmpty() || zona.isEmpty() || duracion == null || duracion <= 0) {
                    Toast.makeText(
                        requireContext(),
                        "Completa todos los campos con una duracion valida",
                        Toast.LENGTH_SHORT
                    ).show()
                    return@setPositiveButton
                }

                alGuardar(nombre, monitor, duracion, zona, urlImagen, claseExistente?.identificador)
            }
            .setNegativeButton("Cancelar", null)
            .create()
    }
}