package com.example.baseapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.baseapp.databinding.ActivityMainBinding

class ActividadPrincipal : AppCompatActivity() {

    private lateinit var diseno: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        diseno = ActivityMainBinding.inflate(layoutInflater)
        setContentView(diseno.root)
    }
}