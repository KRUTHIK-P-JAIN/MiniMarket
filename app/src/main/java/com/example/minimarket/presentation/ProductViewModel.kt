package com.example.minimarket.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.minimarket.domain.Product
import com.example.minimarket.domain.ProductUseCase
import com.example.minimarket.utils.NetworkResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class ProductListState {
    data object Loading: ProductListState()
    data class Success(val products: List<Product>): ProductListState()
    data object Error: ProductListState()
}

@HiltViewModel
class ProductViewModel @Inject constructor(
    private val useCase: ProductUseCase
): ViewModel()  {
    private val _state = MutableStateFlow<ProductListState>(ProductListState.Loading)
    val state: StateFlow<ProductListState> = _state

    init {
        fetchProducts()
    }

    private fun fetchProducts() {
        viewModelScope.launch {
            useCase.getProducts()
                .onStart {
                    _state.value = ProductListState.Loading
                }
                .catch { e ->
                    _state.value = ProductListState.Error
                }
                .collect { result ->
                    _state.value = when(result) {
                        is NetworkResult.Success -> ProductListState.Success(result.data)
                        is NetworkResult.Error -> {
                            Log.d("Error1", result.message)
                            ProductListState.Error
                        }
                        NetworkResult.Loading -> ProductListState.Loading
                    }
                }
        }
    }
}