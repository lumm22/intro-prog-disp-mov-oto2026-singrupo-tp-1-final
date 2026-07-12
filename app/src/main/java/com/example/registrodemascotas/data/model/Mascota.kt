package com.example.registrodemascotas.data.model

/** Datos requeridos por la consigna para una mascota registrada. */
data class Mascota(
    val id: Long,
    val nombre: String,
    val especie: String,
    val raza: String,
    val edad: Int,
    val peso: Double,
)
