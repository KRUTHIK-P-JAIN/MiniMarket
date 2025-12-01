package com.example.minimarket.data.remote

import com.example.minimarket.data.local.ProductEntity
import com.example.minimarket.data.remote.Endpoints.PRODUCTS
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import jakarta.inject.Inject

interface ProductApiService {
    suspend fun getProducts(): List<ProductDTO>
}

class ProductApiServiceImpl @Inject constructor(
    private val client: HttpClient,
): ProductApiService {
    override suspend fun getProducts(): List<ProductDTO> {
        return client.get("$BASE_URL$PRODUCTS").body()
    }
}
