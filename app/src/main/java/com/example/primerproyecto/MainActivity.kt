package com.example.primerproyecto

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val btnIrMenu = findViewById<Button>(R.id.btnIrMenu)
        val nombre = findViewById<EditText>(R.id.etNombre)
        val password = findViewById<EditText>(R.id.etPassword)
        val email = findViewById<EditText>(R.id.etEmail)

        btnIrMenu.setOnClickListener {

            val nombreToString =  nombre.text.toString()
            val passwordToString = password.text.toString()
            val emailToString = email.text.toString()

            if(nombreToString.isEmpty() || passwordToString.isEmpty() || emailToString.isEmpty()) {
                Toast.makeText(this, "Completar todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if(passwordToString.length < 4){
                Toast.makeText(this, "La contraseña debe tener al menos 4 caracteres", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val intent = Intent(this, MenuActivity::class.java)
            startActivity(intent)
        }
    }
}