package com.example.baseapp.dialogos

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import androidx.fragment.app.DialogFragment
import com.example.baseapp.databinding.DialogoBorrarClaseBinding
import com.example.baseapp.modelos.ClaseGimnasio

class DialogoBorrarClase(
    private val clase: ClaseGimnasio,
    private val alConfirmarBorrado: (ClaseGimnasio) -> Unit) : DialogFragment() {

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val diseno = DialogoBorrarClaseBinding.inflate(layoutInflater)
        diseno.textoConfirmarBorrado.text =
            "¿Seguro que quieres borrar la clase \"${clase.nombre}\"?"

        return AlertDialog.Builder(requireContext())
            .setTitle("Borrar clase")
            .setView(diseno.root)
            .setPositiveButton("Borrar") { _, _ ->
                alConfirmarBorrado(clase)
            }
            .setNegativeButton("Cancelar", null)
            .create()
    }
}