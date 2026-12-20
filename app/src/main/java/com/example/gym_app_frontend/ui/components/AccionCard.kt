package com.example.gym_app_frontend.ui.components


import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

/**
 * Tarjeta de "¿Qué quieres hacer?". Con [destacada] se pinta con el color del coach
 * (como "Ir al entrenamiento"); si no, es blanca con borde.
 */
@Composable
fun TarjetaAccion(
    titulo: String,
    subtitulo: String,
    icono: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    destacada: Boolean = false,
) {
    val colores = MaterialTheme.colorScheme
    val forma = RoundedCornerShape(16.dp)
    val fondo = if (destacada) colores.primary else Color.White
    val texto = if (destacada) colores.onPrimary else colores.onSurface
    val fondoIcono = if (destacada) colores.onPrimary.copy(alpha = 0.2f) else colores.primaryContainer

    Surface(
        modifier = modifier
            .heightIn(min = 48.dp)
            .clip(forma)
            .clickable(onClick = onClick),
        shape = forma,
        color = fondo,
        contentColor = texto,
        border = if (destacada) null else BorderStroke(1.dp, colores.primaryContainer),
    ) {
        Column(Modifier.padding(14.dp)) {
            Box(
                modifier = Modifier.size(32.dp).background(fondoIcono, CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                Icon(icono, contentDescription = null, modifier = Modifier.size(18.dp))
            }
            Spacer(Modifier.height(8.dp))
            Text(titulo, style = MaterialTheme.typography.titleMedium)
            Text(subtitulo, style = MaterialTheme.typography.bodyMedium, color = texto.copy(alpha = 0.75f))
        }
    }
}
