package com.example.minimarket.data

import android.util.Log
import com.example.minimarket.data.local.ProductDao
import com.example.minimarket.data.local.ProductEntity
import com.example.minimarket.data.remote.ProductApiService
import com.example.minimarket.data.remote.ProductDTO
import com.example.minimarket.domain.Product
import com.example.minimarket.domain.ProductRepository
import com.example.minimarket.utils.NetworkResult
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.io.IOException
import javax.inject.Inject

class ProductRepositoryImpl @Inject constructor(
    private val dao: ProductDao,
    private val apiService: ProductApiService
): ProductRepository {
    override fun getProducts(): Flow<NetworkResult<List<Product>>> = flow {
        try {
            val response = apiService.getProducts()
            val mapped = response.map { it.toDomain() }

            dao.insertProducts(mapped.map { it.toEntity() })

            emit(NetworkResult.Success(mapped))
        } catch (e: IOException) {
            dao.getProducts().map { cachedList ->
                val cached = cachedList.map { it.toDomain() }
                if (cached.isNotEmpty()){
                    emit(NetworkResult.Success(cached))
                } else {
                    emit(NetworkResult.Error("Network Error: ${e.message}"))
                }
            }
        } catch (e: Exception) {
            emit(NetworkResult.Error("Unexpected Error: ${e.message}"))
        }
    }

    private fun ProductDTO.toDomain() =
        Product(id, title, description, price, image)

    private fun ProductEntity.toDomain() =
        Product(id, title, description, price, image)

    private fun Product.toEntity() =
        ProductEntity(id = id, title = title, price = price, description = description, image = image)
}