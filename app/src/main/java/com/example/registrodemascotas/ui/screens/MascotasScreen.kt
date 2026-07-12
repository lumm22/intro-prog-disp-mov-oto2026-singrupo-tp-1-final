package com.example.registrodemascotas.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.registrodemascotas.ui.components.MascotaForm
import com.example.registrodemascotas.ui.components.MascotaItem
import com.example.registrodemascotas.ui.viewmodel.MascotasUiState
import com.example.registrodemascotas.ui.viewmodel.CampoMascota
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MascotasScreen(
    uiState: MascotasUiState,
    onCampoChange: (CampoMascota, String) -> Unit,
    onRegistrar: () -> Boolean,
    onEliminar: (Long) -> Unit,
    modifier: Modifier = Modifier,
) {
    val snackbar = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("Registro de Mascotas", fontWeight = FontWeight.SemiBold) },
                navigationIcon = {
                    Icon(
                        Icons.Default.Pets,
                        contentDescription = null,
                        modifier = Modifier.padding(start = 16.dp, end = 8.dp),
                    )
                },
            )
        },
        snackbarHost = { SnackbarHost(snackbar) },
    ) { innerPadding ->
        // La consigna pide la lista vertical debajo del formulario; ambos viven en una única LazyColumn.
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item(key = "formulario") {
                MascotaForm(
                    form = uiState.formulario,
                    onValueChange = onCampoChange,
                    onRegistrar = {
                        if (onRegistrar()) {
                            scope.launch { snackbar.showSnackbar("Mascota registrada correctamente") }
                        }
                    },
                )
            }

            item(key = "separador") {
                HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
                Text(
                    text = "Mascotas registradas (${uiState.mascotas.size})",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                )
            }

            if (uiState.mascotas.isEmpty()) {
                item(key = "vacio") {
                    Text(
                        text = "Todavía no hay mascotas registradas.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            } else {
                items(items = uiState.mascotas, key = { it.id }) { mascota ->
                    MascotaItem(mascota = mascota, onEliminar = onEliminar)
                }
            }
        }
    }
}
