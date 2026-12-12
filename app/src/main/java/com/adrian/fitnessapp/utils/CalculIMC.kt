
package com.adrian.fitnessapp.utils

class CalculIMC {

    fun calcularIMC(pesKg: Double, alcadaCm: Int): Double {

        require(pesKg > 0) {
            "El pes ha de ser superior a zero"
        }

        require(alcadaCm > 0) {
            "L'alçada ha de ser superior a zero"
        }

        val alcadaMetres = alcadaCm / 100.0

        return pesKg / (alcadaMetres * alcadaMetres)
    }
}
