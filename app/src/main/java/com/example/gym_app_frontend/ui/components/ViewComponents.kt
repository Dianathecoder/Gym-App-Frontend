package com.example.gym_app_frontend.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.gym_app_frontend.Coach
import com.example.gym_app_frontend.ui.theme.Gym_App_FrontendTheme

// Muestrario: todos los componentes en los tres colores de coach.
@Preview(widthDp = 380, heightDp = 1100)
@Composable
fun VistaComponentes() {
    Column {
        Coach.entries.forEach { coach ->
            Gym_App_FrontendTheme(coach = coach) {
                Surface(color = MaterialTheme.colorScheme.background) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(coach.nombre, style = MaterialTheme.typography.titleLarge)
                        Etiqueta("Tu plan de hoy · Relajado", icono = Icons.Filled.DateRange)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            BotonClaro("Personalizar", onClick = {}, icono = Icons.Filled.Settings)
                            BotonOscuro("Ver plan", onClick = {})
                        }
                        BotonPrincipal("Empezar", onClick = {})
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            TarjetaAccion(
                                "Ir al entrenamiento", "Lista con fotos o paso a paso",
                                Icons.Filled.PlayArrow, onClick = {}, modifier = Modifier.weight(1f), destacada = true,
                            )
                            TarjetaAccion(
                                "Hablar con ${coach.nombre}", "Cámbialo con un par de indicaciones",
                                Icons.Filled.Favorite, onClick = {}, modifier = Modifier.weight(1f),
                            )
                        }
                    }
                }
            }
        }
    }
}
