package com.example.mariokartapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var btnComenzar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnComenzar = findViewById(R.id.btnComenzar)

        btnComenzar.setOnClickListener {
            val intent = Intent(this, SeleccionPersonajeActivity::class.java)
            startActivity(intent)
        }
    }
}
