package com.example.baseapp.repositorios

import com.example.baseapp.R
import com.example.baseapp.dao.ClaseDao
import com.example.baseapp.modelos.ClaseGimnasio
import com.example.baseapp.modelos.ZonaGimnasio

object RepositorioGimnasio {
    val claseDao = ClaseDao()

    val zonasGimnasio: List<ZonaGimnasio> = listOf(
        ZonaGimnasio(1, "Sala de máquinas", 40),
        ZonaGimnasio(3, "Entrenamiento Funcional", 20),
        ZonaGimnasio(4, "Crossfit", 18),
        ZonaGimnasio(5, "Grappling", 15),
        ZonaGimnasio(6, "MMA", 12),
        ZonaGimnasio(7, "Jiu Jitsu", 12)


    )

    init {
        if (claseDao.obtenerTodas().isEmpty()) {
            claseDao.insertar(ClaseGimnasio(0, "Hipertrofia Clásica", "Arnold Schwarzenegger", 60, "Sala de máquinas", R.drawable.foto_1))
            claseDao.insertar(ClaseGimnasio(0, "Acondicionamiento Total", "Marcos Vázquez", 45, "Entrenamiento Funcional", R.drawable.foto_2))
            claseDao.insertar(ClaseGimnasio(0, "WOD de Alta Intensidad", "Mat Fraser", 60, "Crossfit", R.drawable.foto_3))
            claseDao.insertar(ClaseGimnasio(0, "Grappling y Lucha", "Gordon Ryan", 60, "Grappling", R.drawable.foto_4))
            claseDao.insertar(ClaseGimnasio(0, "MMA y Combate", "Ilia Topuria", 60, "MMA", R.drawable.foto_5))
            claseDao.insertar(ClaseGimnasio(0, "Jiu Jitsu Brasileño", "Marcelo Garcia", 60, "Jiu Jitsu", R.drawable.foto_6))
        }
    }
}