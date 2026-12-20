package com.example.gym_app_frontend.ui.screens

import com.example.gym_app_frontend.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.gym_app_frontend.ui.components.LightButton
import com.example.gym_app_frontend.ui.components.PrimaryButton
import com.example.gym_app_frontend.ui.theme.AppgymTheme

@Composable
fun WelcomeScreen(
    onSignUpClick: () -> Unit,
    onLoginClick: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .safeDrawingPadding() // don't draw under the status bar
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Spacer(Modifier.weight(1f)) // pushes the content to the bottom
        Text(stringResource(R.string.welcome_title), style = MaterialTheme.typography.headlineMedium)
        Text(
            stringResource(R.string.welcome_subtitle),
            style = MaterialTheme.typography.bodyLarge,
        )
        Spacer(Modifier.height(8.dp))
        PrimaryButton(stringResource(R.string.action_create_account), onClick = onSignUpClick, modifier = Modifier.fillMaxWidth())
        LightButton(stringResource(R.string.action_have_account), onClick = onLoginClick, modifier = Modifier.fillMaxWidth())
    }
}

@Preview
@Composable
private fun WelcomeScreenPreview() {
    AppgymTheme { WelcomeScreen(onSignUpClick = {}, onLoginClick = {}) }
}
