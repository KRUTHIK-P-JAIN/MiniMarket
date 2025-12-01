package com.example.minimarket.domain

data class Product(
    val id: Int,
    val title: String,
    val description: String,
    val price: Double,
    val image: String
)
