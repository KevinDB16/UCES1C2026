package com.example.primerproyecto


import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView


import androidx.recyclerview.widget.RecyclerView

class SocioAdapter(
    private val lista: MutableList<Socio>

): RecyclerView.Adapter<SocioAdapter.ViewHolder>() {

    class ViewHolder(
        vista: View

    ): RecyclerView.ViewHolder(vista){

        val tvNombre =
            vista.findViewById<TextView>(
                R.id.tvNombre
            )

        val btnEliminar =
            vista.findViewById<Button>(
                R.id.btnEliminar
            )

    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int

    ): ViewHolder {

        val vista =
            LayoutInflater
                .from(parent.context)
                .inflate(
                    R.layout.item_socio,
                    parent,
                    false
                )

        return ViewHolder(vista)

    }

    override fun getItemCount(): Int {

        return lista.size

    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val socio = lista[position]

        holder.tvNombre.text =
            "${socio.nombre} - ${socio.dni}"

        holder.btnEliminar
            .setOnClickListener {

                lista.removeAt(position)

                notifyDataSetChanged()

            }

    }

}