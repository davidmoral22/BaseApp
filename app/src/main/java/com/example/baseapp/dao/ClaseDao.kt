package com.example.baseapp.dao

import com.example.baseapp.modelos.ClaseGimnasio

class ClaseDao {
    private val listaClases = mutableListOf<ClaseGimnasio>()
    private var siguienteId = 1

    fun obtenerTodas(): List<ClaseGimnasio> = listaClases.toList()

    fun buscarPorId(identificador: Int): ClaseGimnasio? = listaClases.find { it.identificador == identificador }

    fun insertar(clase: ClaseGimnasio): ClaseGimnasio {
        val nuevaClase = clase.copy(identificador = siguienteId++)
        listaClases.add(nuevaClase)
        return nuevaClase
    }

    fun actualizar(claseActualizada: ClaseGimnasio): Boolean {
        val posicion = listaClases.indexOfFirst { it.identificador == claseActualizada.identificador
        }
        if (posicion == -1) return false
        listaClases[posicion] = claseActualizada
            return true
    }

    fun eliminarPorId(identificador: Int): Boolean = listaClases.removeIf { it.identificador == identificador }
}