package com.example.alegarme

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Topic(
    @StringRes val nameRes: Int,
    val availableCourses: Int,
    @DrawableRes val imageRes: Int
)