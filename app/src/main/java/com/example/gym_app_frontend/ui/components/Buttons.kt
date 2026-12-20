package com.example.gym_app_frontend.ui.components


import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

/** Botón con el color del coach. Para la acción más importante de la pantalla. */
@Composable
fun BotonPrincipal(texto: String, onClick: () -> Unit, modifier: Modifier = Modifier, icono: ImageVector? = null) =
    BotonBase(texto, onClick, modifier, icono, MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.onPrimary)

/** Botón oscuro, como "Ver plan". */
@Composable
fun BotonOscuro(texto: String, onClick: () -> Unit, modifier: Modifier = Modifier, icono: ImageVector? = null) =
    BotonBase(texto, onClick, modifier, icono, MaterialTheme.colorScheme.secondary, MaterialTheme.colorScheme.onSecondary)

/** Botón blanco con borde, como "Personalizar". */
@Composable
fun BotonClaro(texto: String, onClick: () -> Unit, modifier: Modifier = Modifier, icono: ImageVector? = null) =
    BotonBase(
        texto, onClick, modifier, icono,
        fondo = Color.White,
        contenido = MaterialTheme.colorScheme.secondary,
        borde = BorderStroke(1.dp, MaterialTheme.colorScheme.primaryContainer),
    )

// Los tres botones comparten forma y tamaño: solo cambian los colores.
@Composable
private fun BotonBase(
    texto: String,
    onClick: () -> Unit,
    modifier: Modifier,
    icono: ImageVector?,
    fondo: Color,
    contenido: Color,
    borde: BorderStroke? = null,
) {
    Button(
        onClick = onClick,
        modifier = modifier.heightIn(min = 48.dp), // mínimo de accesibilidad
        shape = CircleShape,
        border = borde,
        colors = ButtonDefaults.buttonColors(containerColor = fondo, contentColor = contenido),
    ) {
        if (icono != null) {
            Icon(icono, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(8.dp))
        }
        Text(texto, style = MaterialTheme.typography.titleMedium)
    }
}
