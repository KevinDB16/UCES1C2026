package com.example.primerproyecto

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class SQLiteHelper(context: Context): SQLiteOpenHelper(context, "clubdeportivo.db", null, 1){

    override fun onCreate(db:SQLiteDatabase) {
        db.execSQL(
            //Raw String
            """
            CREATE TABLE Socios(
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nombre TEXT,
                dni TEXT
            )    
            """

        )
    }

    override fun onUpgrade(db:SQLiteDatabase, oldVersion:Int, newVersion:Int) {
        TODO("Not yet implemented")
    }

    fun insertarSocio(nombre: String, dni: String){
        val db = writableDatabase
        val valores = ContentValues()
        valores.put("nombre", nombre)
        valores.put("dni", dni)
        db.insert("Socios", null, valores)
    }
}