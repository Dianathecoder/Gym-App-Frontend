package com.example.gym_app_frontend

import androidx.annotation.StringRes

/**
 * The three coaches. [displayName] is a proper noun (same in every language);
 * [styleRes] is translated, so it's a string resource.
 */
enum class Coach(val displayName: String, @StringRes val styleRes: Int) {
    LUCIA("Lucía", R.string.coach_style_lucia),
    HUGO("Hugo", R.string.coach_style_hugo),
    MARTA("Marta", R.string.coach_style_marta),
}
