package com.example.practica1menulateraldeslizante

import androidx.annotation.DrawableRes

data class GalleryItem(
    @DrawableRes val imageResource: Int,
    val title: String
)
