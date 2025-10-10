package com.example.artspace

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Imagen (
    @StringRes val titulo: Int,
    @StringRes val descripcion: Int,
    val anho: Int,
    @DrawableRes val imgSource: Int
)


public val imagenes = listOf(
    Imagen(R.string.nom_img_1, R.string.desc_art_1,2001, R.drawable.arte1),
    Imagen(R.string.nom_img_2, R.string.descr_img_2,2022, R.drawable.arte2),
    Imagen(R.string.nom_img_3, R.string.descr_img_3,2024, R.drawable.arte3)
)