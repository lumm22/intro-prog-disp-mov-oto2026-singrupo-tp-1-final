package com.example.registrodemascotas.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.example.registrodemascotas.data.model.Mascota
import com.example.registrodemascotas.ui.viewmodel.MascotaValidator.normalizarDecimal
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class MascotasViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(MascotasUiState())
    val uiState: StateFlow<MascotasUiState> = _uiState.asStateFlow()

    private var siguienteId = 1L

    fun actualizarCampo(campo: CampoMascota, valor: String) {
        _uiState.update { state ->
            val form = state.formulario
            val actualizado = when (campo) {
                CampoMascota.NOMBRE -> form.copy(nombre = valor)
                CampoMascota.ESPECIE -> form.copy(especie = valor)
                CampoMascota.RAZA -> form.copy(raza = valor)
                CampoMascota.EDAD -> form.copy(edad = valor.filter(Char::isDigit))
                CampoMascota.PESO -> form.copy(
                    peso = valor.filter { it.isDigit() || it == ',' || it == '.' }
                )
            }
            state.copy(
                formulario = actualizado.copy(
                    errores = actualizado.errores - campo
                )
            )
        }
    }

    fun registrarMascota(): Boolean {
        val form = _uiState.value.formulario
        val errores = MascotaValidator.validar(form)
        if (errores.isNotEmpty()) {
            _uiState.update { it.copy(formulario = form.copy(errores = errores)) }
            return false
        }

        val mascota = Mascota(
            id = siguienteId++,
            nombre = form.nombre.trim(),
            especie = form.especie.trim(),
            raza = form.raza.trim(),
            edad = requireNotNull(form.edad.toIntOrNull()),
            peso = requireNotNull(form.peso.normalizarDecimal().toDoubleOrNull()),
        )

        _uiState.update { state ->
            state.copy(
                formulario = MascotaFormState(),
                mascotas = state.mascotas + mascota,
            )
        }
        return true
    }

    fun eliminarMascota(id: Long) {
        _uiState.update { state ->
            state.copy(mascotas = state.mascotas.filterNot { it.id == id })
        }
    }
}
