package com.example.registrodemascotas.ui.viewmodel

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MascotaValidatorTest {
    @Test
    fun `formulario completo es valido`() {
        val form = MascotaFormState(
            nombre = "Luna",
            especie = "Perro",
            raza = "Mestiza",
            edad = "4",
            peso = "12,5",
        )

        assertTrue(MascotaValidator.validar(form).isEmpty())
    }

    @Test
    fun `formulario vacio informa todos los errores`() {
        val errores = MascotaValidator.validar(MascotaFormState())
        assertEquals(5, errores.size)
    }

    @Test
    fun `edad negativa o peso cero son invalidos`() {
        val form = MascotaFormState(
            nombre = "Michi",
            especie = "Gato",
            raza = "Común",
            edad = "-1",
            peso = "0",
        )

        val errores = MascotaValidator.validar(form)
        assertTrue(CampoMascota.EDAD in errores)
        assertTrue(CampoMascota.PESO in errores)
    }
}
