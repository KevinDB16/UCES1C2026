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

class MenuActivity : AppCompatActivity() {

    val listaSocios = mutableListOf<Socio>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        val socios = findViewById<LinearLayout>(R.id.cardSocios)
        val pagos = findViewById<LinearLayout>(R.id.cardPagos)
        val reportes = findViewById<LinearLayout>(R.id.cardReportes)

        socios.setOnClickListener {
            Toast.makeText(this, "Entrando a socios", Toast.LENGTH_SHORT).show()

            val vista = layoutInflater.inflate(R.layout.dialog_socio, null)

            val etNombre = vista.findViewById<EditText>(R.id.etNombre)
            val etDni = vista.findViewById<EditText>(R.id.etDni)
            val etTelefono = vista.findViewById<EditText>(R.id.etTelefono)

            val dialog = AlertDialog.Builder(this)
                .setTitle("Nuevo Socio")
                .setView(vista)
                .setPositiveButton("Guardar"){_, _ ->
                    val nombreToString = etNombre.text.toString()
                    val dniToString = etDni.text.toString()
                    val telefonoToString = etTelefono.text.toString()


                    val socio = Socio(nombreToString,
                        dniToString,
                        if(telefonoToString.isEmpty()) null else telefonoToString
                        )

                    listaSocios.add(socio)

                    for(s in listaSocios){
                        println("${s.nombre} - ${s.dni}")
                    }

                    Toast.makeText(this, "Socio: $nombreToString", Toast.LENGTH_LONG).show()
                }

                .setNegativeButton("Cancelar", null)
                .create()
                .show()
        }




        pagos.setOnClickListener {
            Toast.makeText(this, "Pagos", Toast.LENGTH_SHORT).show()
        }
        reportes.setOnClickListener {
            Toast.makeText(this, "Reportes", Toast.LENGTH_SHORT).show()
        }
    }
}