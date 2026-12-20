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

/** Button in the coach color. For the most important action on the screen. */
@Composable
fun PrimaryButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier, icon: ImageVector? = null) =
    BaseButton(text, onClick, modifier, icon, MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.onPrimary)

/** Dark button, like "Ver plan". */
@Composable
fun DarkButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier, icon: ImageVector? = null) =
    BaseButton(text, onClick, modifier, icon, MaterialTheme.colorScheme.secondary, MaterialTheme.colorScheme.onSecondary)

/** White button with a border, like "Personalizar". */
@Composable
fun LightButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier, icon: ImageVector? = null) =
    BaseButton(
        text, onClick, modifier, icon,
        containerColor = Color.White,
        contentColor = MaterialTheme.colorScheme.secondary,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primaryContainer),
    )

// The three buttons share shape and size: only the colors change.
@Composable
private fun BaseButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier,
    icon: ImageVector?,
    containerColor: Color,
    contentColor: Color,
    border: BorderStroke? = null,
) {
    Button(
        onClick = onClick,
        modifier = modifier.heightIn(min = 48.dp), // accessibility minimum
        shape = CircleShape,
        border = border,
        colors = ButtonDefaults.buttonColors(containerColor = containerColor, contentColor = contentColor),
    ) {
        if (icon != null) {
            Icon(icon, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(8.dp))
        }
        Text(text, style = MaterialTheme.typography.titleMedium)
    }
}
