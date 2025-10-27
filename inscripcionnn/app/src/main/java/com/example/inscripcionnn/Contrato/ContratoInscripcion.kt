package com.example.inscripcionnn.Contrato

interface ContratoInscripcion {
    interface Modelo {
        fun calcularDescuento(promedio: Float): Double
        fun calcularTotal(cuota: Double, descuento: Double): Double
    }

    interface Vista {
        fun mostrarResultado(nombre: String, matricula: String, carrera: String, promedio: Float, descuento: Double, total: Double)
        fun mostrarError(msg: String)
    }

    interface Presentador {
        fun procesarInscripcion(matricula: String, nombre: String, carrera: String, promedio: Float)
    }
}