package com.example.inscripcionnn.Presentador

import com.example.inscripcionnn.Contrato.ContratoInscripcion
import com.example.inscripcionnn.Modelo.InscripcionModel

class InscripcionPresenter (private val vista: ContratoInscripcion.Vista) :
    ContratoInscripcion.Presentador {
    private val modelo = InscripcionModel()
    private val cuota = 1500.0

    override fun procesarInscripcion(
        matricula: String,
        nombre: String,
        carrera: String,
        promedio: Float
    ) {
        if (matricula.isEmpty() || nombre.isEmpty()) {
            vista.mostrarError("Por favor, completa todos los campos.")
            return
        }

        val descuento = modelo.calcularDescuento(promedio)
        val total = modelo.calcularTotal(cuota, descuento)

        vista.mostrarResultado(nombre, matricula, carrera, promedio, descuento, total)
    }
}
