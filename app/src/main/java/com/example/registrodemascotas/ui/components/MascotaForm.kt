package com.example.registrodemascotas.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.registrodemascotas.ui.viewmodel.CampoMascota
import com.example.registrodemascotas.ui.viewmodel.MascotaFormState

@Composable
fun MascotaForm(
    form: MascotaFormState,
    onValueChange: (CampoMascota, String) -> Unit,
    onRegistrar: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        CampoTexto("Nombre", form.nombre, CampoMascota.NOMBRE, form, onValueChange)
        CampoTexto("Especie", form.especie, CampoMascota.ESPECIE, form, onValueChange)
        CampoTexto("Raza", form.raza, CampoMascota.RAZA, form, onValueChange)

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            CampoTexto(
                etiqueta = "Edad",
                valor = form.edad,
                campo = CampoMascota.EDAD,
                form = form,
                onValueChange = onValueChange,
                keyboardType = KeyboardType.Number,
                modifier = Modifier.weight(1f),
            )
            CampoTexto(
                etiqueta = "Peso (kg)",
                valor = form.peso,
                campo = CampoMascota.PESO,
                form = form,
                onValueChange = onValueChange,
                keyboardType = KeyboardType.Decimal,
                modifier = Modifier.weight(1f),
            )
        }

        Button(
            onClick = onRegistrar,
            modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
        ) {
            Icon(Icons.Default.Add, contentDescription = null)
            Text("Registrar mascota", modifier = Modifier.padding(start = 8.dp))
        }
    }
}

@Composable
private fun CampoTexto(
    etiqueta: String,
    valor: String,
    campo: CampoMascota,
    form: MascotaFormState,
    onValueChange: (CampoMascota, String) -> Unit,
    modifier: Modifier = Modifier,
    keyboardType: KeyboardType = KeyboardType.Text,
) {
    val error = form.errores[campo]
    OutlinedTextField(
        value = valor,
        onValueChange = { onValueChange(campo, it) },
        label = { Text(etiqueta) },
        modifier = modifier.fillMaxWidth(),
        singleLine = true,
        isError = error != null,
        supportingText = error?.let { mensaje -> { Text(mensaje) } },
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
    )
}
