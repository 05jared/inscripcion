package com.example.inscripcionnn.Vistas

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.inscripcionnn.Contrato.ContratoInscripcion
import com.example.inscripcionnn.Presentador.InscripcionPresenter
import com.example.inscripcionnn.R

class InscripcionView : AppCompatActivity(), ContratoInscripcion.Vista {
    private lateinit var presenter: ContratoInscripcion.Presentador
    private lateinit var edtMatricula: EditText
    private lateinit var edtNombre: EditText
    private lateinit var edtPromedio: EditText
    private lateinit var spnCarrera: Spinner
    private lateinit var btnRegistrar: Button


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        presenter = InscripcionPresenter(this)

        edtMatricula = findViewById(R.id.edtMatricula)
        edtNombre = findViewById(R.id.edtNombre)
        edtPromedio = findViewById(R.id.edtPromedio)
        spnCarrera = findViewById(R.id.spnCarrera)
        btnRegistrar = findViewById(R.id.btnRegistrar)

        val carreras = arrayOf("Ingeniería en Software", "Diseño Gráfico", "Administración", "Turismo")
        val adaptador = ArrayAdapter(this, android.R.layout.simple_spinner_item, carreras)
        adaptador.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spnCarrera.adapter = adaptador

        btnRegistrar.setOnClickListener {
            val matricula = edtMatricula.text.toString()
            val nombre = edtNombre.text.toString()
            val carrera = spnCarrera.selectedItem.toString()
            val promedio = edtPromedio.text.toString().toFloatOrNull() ?: 0f // Validación de promedio

            presenter.procesarInscripcion(matricula, nombre, carrera, promedio)
        }
    }

    // Un único método para mostrar el resultado
    override fun mostrarResultado(
        nombre: String,
        matricula: String,
        carrera: String,
        promedio: Float,
        descuento: Double,
        total: Double
    ) {
        val intent = Intent(this, ResultadoInscripcionView::class.java)
        intent.putExtra("nombre", nombre)
        intent.putExtra("matricula", matricula)
        intent.putExtra("carrera", carrera)
        intent.putExtra("promedio", promedio)
        intent.putExtra("descuento", descuento)
        intent.putExtra("total", total) // Cambié "cuotaFinal" a "total"
        startActivity(intent)
    }

    // Método para mostrar mensajes de error
    override fun mostrarError(msg: String) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
    }
}