package com.example.minimarket.domain

import com.example.minimarket.utils.NetworkResult
import kotlinx.coroutines.flow.Flow

interface ProductRepository {
    fun getProducts(): Flow<NetworkResult<List<Product>>>
}