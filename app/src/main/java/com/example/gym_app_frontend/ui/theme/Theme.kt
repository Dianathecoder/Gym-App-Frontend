package com.example.gym_app_frontend.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.example.gym_app_frontend.Coach

// Misma receta para los tres coaches: solo cambian los colores.
private fun esquema(principal: Color, tarjeta: Color, oscuro: Color, fondo: Color) =
    lightColorScheme(
        primary = principal, onPrimary = Color.White,
        primaryContainer = tarjeta, onPrimaryContainer = oscuro,
        secondary = oscuro, onSecondary = Color.White,
        background = fondo, onBackground = oscuro,
        surface = fondo, onSurface = oscuro,
    )

private fun coloresDe(coach: Coach) = when (coach) {
    Coach.LUCIA -> esquema(LuciaPrincipal, LuciaTarjeta, LuciaOscuro, LuciaFondo)
    Coach.MARTA -> esquema(MartaPrincipal, MartaTarjeta, MartaOscuro, MartaFondo)
    Coach.HUGO -> esquema(HugoPrincipal, HugoTarjeta, HugoOscuro, HugoFondo)
}

@Composable
fun Gym_App_FrontendTheme(
    coach: Coach = Coach.LUCIA,
    content: @Composable () -> Unit
) {
    MaterialTheme(colorScheme = coloresDe(coach), typography = Typography, content = content)
}
