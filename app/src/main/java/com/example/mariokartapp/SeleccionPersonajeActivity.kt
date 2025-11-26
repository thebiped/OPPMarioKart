package com.example.mariokartapp

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.PagerSnapHelper
import androidx.recyclerview.widget.RecyclerView

class SeleccionPersonajeActivity : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var btnSeleccionar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_seleccion_personaje)

        recyclerView = findViewById(R.id.recyclerView)
        btnSeleccionar = findViewById(R.id.btnSeleccionar)

        val adapter = PersonajeAdapter(ListaPersonajes.personajes)
        recyclerView.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        recyclerView.adapter = adapter

        // SnapHelper para centrar un item
        val snapHelper = PagerSnapHelper()
        snapHelper.attachToRecyclerView(recyclerView)

        // Botón seleccionar personaje
        btnSeleccionar.setOnClickListener {
            val layoutManager = recyclerView.layoutManager as LinearLayoutManager
            val position = layoutManager.findFirstCompletelyVisibleItemPosition()
            if (position != RecyclerView.NO_POSITION) {
                val personajeSeleccionado = ListaPersonajes.personajes[position]

                // Inflar layout del modal
                val dialogView = layoutInflater.inflate(R.layout.dialog_personaje_seleccionado, null)
                val imgPersonaje = dialogView.findViewById<ImageView>(R.id.imgPersonajeSeleccionado)
                val txtMensaje = dialogView.findViewById<TextView>(R.id.txtMensajeSeleccion)

                imgPersonaje.setImageResource(personajeSeleccionado.imagen)
                txtMensaje.text = "Has seleccionado a ${personajeSeleccionado.nombre}"

                val dialog = android.app.AlertDialog.Builder(this)
                    .setView(dialogView)
                    .create()

                dialog.show()

                // Hacer que se cierre automáticamente después de 2 segundos
                dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
                dialogView.postDelayed({ dialog.dismiss() }, 2000)
            }
        }


        // Actualizar borde cuando el scroll se detiene
        recyclerView.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrollStateChanged(recyclerView: RecyclerView, newState: Int) {
                super.onScrollStateChanged(recyclerView, newState)
                if (newState == RecyclerView.SCROLL_STATE_IDLE) {
                    val layoutManager = recyclerView.layoutManager as LinearLayoutManager
                    val position = layoutManager.findFirstCompletelyVisibleItemPosition()
                    if (position != RecyclerView.NO_POSITION) {
                        adapter.apply {
                            val oldPos = selectedPosition
                            selectedPosition = position
                            notifyItemChanged(oldPos)
                            notifyItemChanged(selectedPosition)
                        }
                    }
                }
            }
        })
    }
}
