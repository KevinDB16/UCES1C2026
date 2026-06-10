package com.example.primerproyecto
import android.os.Bundle
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast

import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.primerproyecto.R
import com.example.primerproyecto.Socio


class MenuActivity : AppCompatActivity() {

    val listaSocios = mutableListOf<Socio>()

    lateinit var adapter: SocioAdapter
    lateinit var helper: SQLiteHelper
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_menu)

        helper = SQLiteHelper(this)

        val cardSocios =
            findViewById<LinearLayout>(
                R.id.cardSocios
            )

        val rvSocios =
            findViewById<RecyclerView>(
                R.id.rvSocios
            )

        adapter = SocioAdapter(listaSocios, helper)

        listaSocios.addAll(helper.obtenerSocios())

        rvSocios.layoutManager = LinearLayoutManager(this)

        rvSocios.adapter =
            adapter

        cardSocios.setOnClickListener {

            Toast.makeText(
                this,
                "Entrando a Socios",
                Toast.LENGTH_SHORT
            ).show()

            val vista =
                layoutInflater.inflate(
                    R.layout.dialog_socio,
                    null
                )

            val etNombre =
                vista.findViewById<EditText>(
                    R.id.etNombre
                )

            val etDni =
                vista.findViewById<EditText>(
                    R.id.etDni
                )

            val dialog =
                AlertDialog.Builder(this)

                    .setTitle(
                        "Nuevo Socio"
                    )

                    .setView(vista)

                    .setPositiveButton(
                        "Guardar"
                    ) { _, _ ->

                        val nombreToString =
                            etNombre.text
                                .toString()

                        val dniToString =
                            etDni.text
                                .toString()


                        helper.insertarSocio(nombreToString, dniToString)


                        val socio =
                            Socio(
                                nombreToString,
                                dniToString
                            )

                        listaSocios.add(
                            socio
                        )

                        adapter
                            .notifyDataSetChanged()

                        Toast.makeText(
                            this,
                            "Socio agregado",
                            Toast.LENGTH_LONG
                        ).show()

                    }

                    .setNegativeButton(
                        "Cancelar",
                        null
                    )

                    .create()

            dialog.show()

        }

    }

}