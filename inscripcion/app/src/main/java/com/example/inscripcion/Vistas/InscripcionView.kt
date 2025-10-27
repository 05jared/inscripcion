package com.example.inscripcion.Vistas

import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity
import com.example.inscripcion.Contrato.ContratoInscripcion

class InscripcionView: AppCompatActivity(), ContratoInscripcion.Vista {

    private lateinit var presenter: ContratoInscripcion.Presentador
    private lateinit var edtMatricula: EditText
    private lateinit var edtNombre: EditText
    private lateinit var edtPromedio: EditText
    private lateinit var spnCarrera: Spinner
    private lateinit var btnRegistrar: Button

























    override fun mostrarResultado(
        nombre: String,
        matricula: String,
        carrera: String,
        promedio: Float,
        descuento: Double,
        total: Double
    ) {
        TODO("Not yet implemented")
    }

    override fun mostrarError(msg: String) {
        TODO("Not yet implemented")
    }
}