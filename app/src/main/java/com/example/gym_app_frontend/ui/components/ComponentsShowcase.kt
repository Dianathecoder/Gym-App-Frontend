package com.example.gym_app_frontend.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.gym_app_frontend.Coach
import com.example.gym_app_frontend.R
import com.example.gym_app_frontend.ui.theme.AppgymTheme

// Showcase: every component in the three coach colors.
@Preview(widthDp = 380, heightDp = 1300)
@Composable
fun ComponentsShowcase() {
    Column {
        Coach.entries.forEach { coach ->
            AppgymTheme(coach = coach) {
                Surface(color = MaterialTheme.colorScheme.background) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(coach.displayName, style = MaterialTheme.typography.titleLarge)
                        Tag(stringResource(R.string.home_plan_tag, stringResource(coach.styleRes)), icon = Icons.Filled.DateRange)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            LightButton(stringResource(R.string.action_customize), onClick = {}, icon = Icons.Filled.Settings)
                            DarkButton(stringResource(R.string.action_view_plan), onClick = {})
                        }
                        PrimaryButton(stringResource(R.string.action_start), onClick = {})
                        AppTextField(
                            value = "laura@mail.com", onValueChange = {}, label = stringResource(R.string.field_email),
                            modifier = Modifier.fillMaxWidth(), keyboardType = KeyboardType.Email,
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            ActionCard(
                                stringResource(R.string.home_action_train_title), stringResource(R.string.home_action_train_subtitle),
                                Icons.Filled.PlayArrow, onClick = {}, modifier = Modifier.weight(1f), highlighted = true,
                            )
                            ActionCard(
                                stringResource(R.string.home_action_talk_title, coach.displayName), stringResource(R.string.home_action_talk_subtitle),
                                Icons.Filled.Favorite, onClick = {}, modifier = Modifier.weight(1f),
                            )
                        }
                    }
                }
            }
        }
    }
}
