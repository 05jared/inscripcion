package com.example.inscripcionnn.Vistas

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity
import com.example.inscripcionnn.R

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val spinner = findViewById<Spinner>(R.id.spnCarrera)
        val btnIr = findViewById<Button>(R.id.btnRegistrar)

        // Lista de opciones para el menú
        val opciones = listOf("Registrar Inscripción", "Ver Inscripciones", "Consultar Resultados")

        // Adaptador para el Spinner
        val adaptador = ArrayAdapter(this, android.R.layout.simple_spinner_item, opciones)
        adaptador.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adaptador

        // Acción del botón
        btnIr.setOnClickListener {
            val seleccion = spinner.selectedItem.toString()

            val intent = when (seleccion) {
                "Registrar Inscripción" -> Intent(this, InscripcionView::class.java)
                "Ver Inscripciones" -> Intent(this, InscripcionView::class.java)
                "Consultar Resultados" -> Intent(this, ResultadoInscripcionView::class.java)
                else -> null
            }

            intent?.let { startActivity(it) }
        }
    }
}
