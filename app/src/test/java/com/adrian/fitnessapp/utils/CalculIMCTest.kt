package com.adrian.fitnessapp.utils

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class CalculIMCTest {

    private val calculIMC = CalculIMC()

    @Test
    fun calcularIMC_correctament() {
        val resultat = calculIMC.calcularIMC(
            pesKg = 60.0,
            alcadaCm = 165
        )
        assertEquals(22.04, resultat, 0.01)
    }

    @Test
    fun calcularIMC_pesInvalid() {
        assertThrows(IllegalArgumentException::class.java) {
            calculIMC.calcularIMC(0.0, 165)
        }
    }

    @Test
    fun calcularIMC_alcadaInvalida() {
        assertThrows(IllegalArgumentException::class.java) {
            calculIMC.calcularIMC(60.0, 0)
        }
    }
}
