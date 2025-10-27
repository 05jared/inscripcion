package com.example.inscripcionnn.Vistas

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.inscripcionnn.R

class ResultadoInscripcionView: AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resultado_inscripcion)

        val nombre = intent.getStringExtra("nombre")
        val carrera = intent.getStringExtra("carrera")
        val promedio = intent.getDoubleExtra("promedio", 0.0)
        val cuotaFinal = intent.getDoubleExtra("cuotaFinal", 0.0)
        val descuento = intent.getDoubleExtra("descuento", 0.0) * 100

        val txtResultado = findViewById<TextView>(R.id.txtResultado)
        txtResultado.text = """
            Alumno: $nombre
            Carrera: $carrera
            Promedio: $promedio
            Descuento aplicado: $descuento %
            Cuota final a pagar: $cuotaFinal
        """.trimIndent()
    }

}
