package com.example.mariokartapp

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class PersonajeAdapter(
    private val lista: List<Personaje>
) : RecyclerView.Adapter<PersonajeAdapter.PersonajeViewHolder>() {

    internal var selectedPosition = RecyclerView.NO_POSITION

    class PersonajeViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val container: FrameLayout = itemView.findViewById(R.id.containerPersonaje)
        val imgPersonaje: ImageView = itemView.findViewById(R.id.imgPersonaje)
        val txtNombre: TextView = itemView.findViewById(R.id.txtNombre)

        val barVelocidad: ProgressBar = itemView.findViewById(R.id.barVelocidad)
        val barAceleracion: ProgressBar = itemView.findViewById(R.id.barAceleracion)
        val barResistencia: ProgressBar = itemView.findViewById(R.id.barResistencia)
        val barPeso: ProgressBar = itemView.findViewById(R.id.barPeso)

        val txtVelocidadValor: TextView = itemView.findViewById(R.id.txtVelocidadValor)
        val txtAceleracionValor: TextView = itemView.findViewById(R.id.txtAceleracionValor)
        val txtResistenciaValor: TextView = itemView.findViewById(R.id.txtResistenciaValor)
        val txtPesoValor: TextView = itemView.findViewById(R.id.txtPesoValor)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PersonajeViewHolder {
        val vista = LayoutInflater.from(parent.context).inflate(R.layout.item_personaje, parent, false)
        return PersonajeViewHolder(vista)
    }

    override fun onBindViewHolder(holder: PersonajeViewHolder, @SuppressLint("RecyclerView") position: Int) {
        val personaje = lista[position]

        holder.imgPersonaje.setImageResource(personaje.imagen)
        holder.txtNombre.text = personaje.nombre

        holder.barVelocidad.progress = personaje.velocidad
        holder.barAceleracion.progress = personaje.aceleracion
        holder.barResistencia.progress = personaje.resistencia
        holder.barPeso.progress = personaje.peso

        holder.txtVelocidadValor.text = "${personaje.velocidad}/100"
        holder.txtAceleracionValor.text = "${personaje.aceleracion}/100"
        holder.txtResistenciaValor.text = "${personaje.resistencia}/100"
        holder.txtPesoValor.text = "${personaje.peso}/100"

        //  Aplica borde seleccionado o normal
        if (selectedPosition == position) {
            holder.container.setBackgroundResource(R.drawable.border_selected)
        } else {
            holder.container.setBackgroundResource(R.drawable.border_normal)
        }

        // Cuando se hace click, actualiza seleccionado
        holder.itemView.setOnClickListener {
            val oldPosition = selectedPosition
            selectedPosition = position
            notifyItemChanged(oldPosition)
            notifyItemChanged(selectedPosition)
        }
    }

    override fun getItemCount(): Int = lista.size
}


