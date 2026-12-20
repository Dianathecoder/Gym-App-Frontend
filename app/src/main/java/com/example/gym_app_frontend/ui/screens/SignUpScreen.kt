package com.example.gym_app_frontend.ui.screens

import com.example.gym_app_frontend.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.gym_app_frontend.ui.components.PrimaryButton
import com.example.gym_app_frontend.ui.components.AppTextField
import com.example.gym_app_frontend.ui.theme.AppgymTheme

@Composable
fun SignUpScreen(
    onAccountCreated: () -> Unit,
    onGoToLogin: () -> Unit,
) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .safeDrawingPadding()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(stringResource(R.string.signup_title), style = MaterialTheme.typography.headlineMedium)
        AppTextField(name, { name = it }, stringResource(R.string.field_name), Modifier.fillMaxWidth())
        AppTextField(email, { email = it }, stringResource(R.string.field_email), Modifier.fillMaxWidth(), keyboardType = KeyboardType.Email)
        AppTextField(password, { password = it }, stringResource(R.string.field_password), Modifier.fillMaxWidth(), isPassword = true)
        PrimaryButton(stringResource(R.string.action_create_account), onClick = onAccountCreated, modifier = Modifier.fillMaxWidth())
        TextButton(onClick = onGoToLogin) { Text(stringResource(R.string.signup_have_account)) }
    }
}

@Preview
@Composable
private fun SignUpScreenPreview() {
    AppgymTheme { SignUpScreen(onAccountCreated = {}, onGoToLogin = {}) }
}
