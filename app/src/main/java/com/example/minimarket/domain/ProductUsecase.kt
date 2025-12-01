package com.example.minimarket.domain

import javax.inject.Inject

class ProductUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    fun getProducts() = repository.getProducts()
}