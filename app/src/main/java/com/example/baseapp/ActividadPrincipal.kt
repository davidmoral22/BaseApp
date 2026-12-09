package com.example.baseapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.baseapp.databinding.ActivityMainBinding
import com.example.baseapp.fragmentos.ClaseFragmento
import com.example.baseapp.fragmentos.ZonaFragmento

class ActividadPrincipal : AppCompatActivity() {

    private lateinit var diseno: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        diseno = ActivityMainBinding.inflate(layoutInflater)
        setContentView(diseno.root)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.contenedorZonas, ZonaFragmento())
                .replace(R.id.contenedorClases, ClaseFragmento())
                .commit()
        }
    }
}