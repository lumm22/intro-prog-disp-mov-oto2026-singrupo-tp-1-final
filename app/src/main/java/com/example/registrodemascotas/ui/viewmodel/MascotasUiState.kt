package com.example.registrodemascotas.ui.viewmodel

import com.example.registrodemascotas.data.model.Mascota

data class MascotaFormState(
    val nombre: String = "",
    val especie: String = "",
    val raza: String = "",
    val edad: String = "",
    val peso: String = "",
    val errores: Map<CampoMascota, String> = emptyMap(),
)

enum class CampoMascota { NOMBRE, ESPECIE, RAZA, EDAD, PESO }

data class MascotasUiState(
    val formulario: MascotaFormState = MascotaFormState(),
    val mascotas: List<Mascota> = emptyList(),
)
