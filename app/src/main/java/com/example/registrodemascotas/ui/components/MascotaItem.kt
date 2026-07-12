package com.example.registrodemascotas.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.registrodemascotas.data.model.Mascota
import java.text.DecimalFormat

@Composable
fun MascotaItem(
    mascota: Mascota,
    onEliminar: (Long) -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    ) {
        Column(modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)) {
            Text(
                text = mascota.nombre,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 16.dp),
            )

            val datos = listOf(
                "Especie: ${mascota.especie}",
                "Raza: ${mascota.raza}",
                "Edad: ${mascota.edad} años",
                "Peso: ${DecimalFormat("0.##").format(mascota.peso)} kg",
            )

            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                items(datos) { dato ->
                    AssistChip(onClick = {}, label = { Text(dato) })
                }
            }

            TextButton(
                onClick = { onEliminar(mascota.id) },
                modifier = Modifier
                    .padding(horizontal = 8.dp)
                    .semantics { contentDescription = "Eliminar ${mascota.nombre}" },
            ) {
                Icon(Icons.Default.Delete, contentDescription = null)
                Text("Eliminar", modifier = Modifier.padding(start = 6.dp))
            }
        }
    }
}
