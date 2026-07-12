package com.example.registrodemascotas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.registrodemascotas.ui.screens.MascotasScreen
import com.example.registrodemascotas.ui.theme.RegistroDeMascotasTheme
import com.example.registrodemascotas.ui.viewmodel.MascotasViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RegistroDeMascotasTheme {
                val viewModel: MascotasViewModel = viewModel()
                val uiState by viewModel.uiState.collectAsState()

                MascotasScreen(
                    uiState = uiState,
                    onCampoChange = viewModel::actualizarCampo,
                    onRegistrar = viewModel::registrarMascota,
                    onEliminar = viewModel::eliminarMascota,
                )
            }
        }
    }
}
