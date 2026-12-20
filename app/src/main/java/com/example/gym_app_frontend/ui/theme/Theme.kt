package com.example.gym_app_frontend.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.example.gym_app_frontend.Coach

// Same recipe for the three coaches: only the colors change.
private fun coachColorScheme(primary: Color, container: Color, dark: Color, background: Color) =
    lightColorScheme(
        primary = primary, onPrimary = Color.White,
        primaryContainer = container, onPrimaryContainer = dark,
        secondary = dark, onSecondary = Color.White,
        background = background, onBackground = dark,
        surface = background, onSurface = dark,
    )

private fun colorsFor(coach: Coach) = when (coach) {
    Coach.LUCIA -> coachColorScheme(LuciaPrimary, LuciaContainer, LuciaDark, LuciaBackground)
    Coach.MARTA -> coachColorScheme(MartaPrimary, MartaContainer, MartaDark, MartaBackground)
    Coach.HUGO -> coachColorScheme(HugoPrimary, HugoContainer, HugoDark, HugoBackground)
}

@Composable
fun AppgymTheme(
    coach: Coach = Coach.LUCIA,
    content: @Composable () -> Unit,
) {
    MaterialTheme(colorScheme = colorsFor(coach), typography = Typography, content = content)
}
