package com.example.inscripcionnn.Modelo

import com.example.inscripcionnn.Contrato.ContratoInscripcion

class InscripcionModel : ContratoInscripcion.Modelo{
    override fun calcularDescuento(promedio: Float): Double {
        return when {
            promedio > 9.5 -> 0.40;
            promedio >= 8.5 -> 0.20;
            else -> 0.0;
        }
    }

    override fun calcularTotal(cuota: Double, descuento: Double): Double {
        return cuota - (cuota * descuento);
    }


}


