package com.example.baseapp.controladores

import com.example.baseapp.modelos.ClaseGimnasio
import com.example.baseapp.repositorios.RepositorioGimnasio

class ClaseControlador {
    private val dao = RepositorioGimnasio.claseDao

    fun listarClases(): MutableList<ClaseGimnasio> = dao.obtenerTodas().toMutableList()

    fun crearClase(
        nombre: String,
        monitor: String,
        duracionMinutos: Int,
        zona: String
    ): ClaseGimnasio {
        return dao.insertar(
            ClaseGimnasio(
                identificador = 0,
                nombre = nombre.trim(),
                monitor = monitor.trim(),
                duracionMinutos = duracionMinutos,
                zona = zona.trim()
            )
        )
    }

    fun editarClase(clase: ClaseGimnasio): Boolean = dao.actualizar(clase)

    fun borrarClase(identificador: Int): Boolean = dao.eliminarPorId(identificador)
}