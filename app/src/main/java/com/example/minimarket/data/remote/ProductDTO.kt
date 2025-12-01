package com.example.minimarket.data.remote

import kotlinx.serialization.Serializable

@Serializable
data class ProductDTO(
    val id: Int,
    val title: String,
    val description: String,
    val price: Double,
    val image: String
)
