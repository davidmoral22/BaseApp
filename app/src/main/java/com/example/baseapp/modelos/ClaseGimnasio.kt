package com.example.baseapp.modelos

import com.example.baseapp.R

data class ClaseGimnasio(
    val identificador: Int,
    val nombre: String,
    val monitor: String,
    val duracionMinutos: Int,
    val zona: String,
    val recursoImagen: Int = R.drawable.foto_1,
    val urlImagen: String? = null
)