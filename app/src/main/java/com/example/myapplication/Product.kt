
package com.example.myapplication

import androidx.annotation.DrawableRes

data class Product(
    val id: Int,
    val brand: String,
    val name: String,
    val size: String,
    val price: Double,
    @DrawableRes val imageRes: Int
)
    