package com.example.registrodemascotas.ui.viewmodel

object MascotaValidator {
    fun validar(form: MascotaFormState): Map<CampoMascota, String> = buildMap {
        if (form.nombre.isBlank()) put(CampoMascota.NOMBRE, "Ingrese el nombre")
        if (form.especie.isBlank()) put(CampoMascota.ESPECIE, "Ingrese la especie")
        if (form.raza.isBlank()) put(CampoMascota.RAZA, "Ingrese la raza")

        val edad = form.edad.toIntOrNull()
        if (edad == null || edad < 0 || edad > 100) {
            put(CampoMascota.EDAD, "Ingrese una edad válida entre 0 y 100")
        }

        val peso = form.peso.normalizarDecimal().toDoubleOrNull()
        if (peso == null || peso <= 0.0 || peso > 1000.0) {
            put(CampoMascota.PESO, "Ingrese un peso mayor que 0")
        }
    }

    fun String.normalizarDecimal(): String = trim().replace(',', '.')
}
