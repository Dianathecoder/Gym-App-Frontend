package com.example.gym_app_frontend.ui.components

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp


//Defino los campo de texto en la app
@Composable
fun CampoTexto(
    valor: String,
    onValorCambia: (String) -> Unit,        // a quién avisar cuando escriben
    etiqueta: String,                       //"Email", "Contraseña"...
    modifier: Modifier = Modifier,          // tamaño y posición, los decide quien lo usa
    esContrasena: Boolean = false,          // cultar el texto con puntos
    tipoTeclado: KeyboardType = KeyboardType.Text, //teclado de email, de números...
) {
    OutlinedTextField(
        value = valor,
        onValueChange = onValorCambia,
        label = { Text(etiqueta) },
        modifier = modifier,
        singleLine = true,
        shape = RoundedCornerShape(12.dp),              // esquinas
        textStyle = MaterialTheme.typography.bodyLarge,
        visualTransformation = if (esContrasena) PasswordVisualTransformation() else VisualTransformation.None,
        keyboardOptions = KeyboardOptions(keyboardType = if (esContrasena) KeyboardType.Password else tipoTeclado),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = MaterialTheme.colorScheme.primary,            // borde del color del coach al escribir
            unfocusedBorderColor = MaterialTheme.colorScheme.primaryContainer, // borde suave en reposo
            focusedLabelColor = MaterialTheme.colorScheme.primary,
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
        ),
    )
}