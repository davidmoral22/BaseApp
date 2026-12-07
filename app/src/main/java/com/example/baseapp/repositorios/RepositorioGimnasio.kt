package com.example.baseapp.repositorios

import com.example.baseapp.dao.ClaseDao
import com.example.baseapp.modelos.ClaseGimnasio
import com.example.baseapp.modelos.ZonaGimnasio

object RepositorioGimnasio {
    val claseDao = ClaseDao()

    val zonasGimnasio: List<ZonaGimnasio> = listOf(
        ZonaGimnasio(1, "Sala de máquinas", 40),
        ZonaGimnasio(2, "Ciclismo Indoor", 25),
        ZonaGimnasio(3, "Entrenamiento Funcional", 20),
        ZonaGimnasio(4, "Crossfit", 18),
        ZonaGimnasio(5, "Grappling", 15),
        ZonaGimnasio(6, "MMA", 12),
        ZonaGimnasio(7, "Jiu Jitsu", 12)


    )

    init {
        if (claseDao.obtenerTodas().isEmpty()) {
            claseDao.insertar(ClaseGimnasio(0, "Hipertrofia Clásica", "Arnold Schwarzenegger", 60, "Sala de máquinas"))
            claseDao.insertar(ClaseGimnasio(0, "Fondo y Cadencia", "Miguel Induráin", 45, "Ciclismo Indoor"))
            claseDao.insertar(ClaseGimnasio(0, "Acondicionamiento Total", "Marcos Vázquez", 45, "Entrenamiento Funcional"))
            claseDao.insertar(ClaseGimnasio(0, "WOD de Alta Intensidad", "Mat Fraser", 60, "Crossfit"))
            claseDao.insertar(ClaseGimnasio(0, "Grappling y Lucha", "Gordon Ryan", 60, "Grappling"))
            claseDao.insertar(ClaseGimnasio(0, "MMA y Combate", "Ilia Topuria", 60, "MMA"))
            claseDao.insertar(ClaseGimnasio(0, "Jiu Jitsu Brasileño", "Marcelo Garcia", 60, "Jiu Jitsu"))
        }
    }
}