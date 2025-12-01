package com.example.minimarket.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.minimarket.presentation.components.ErrorUI
import com.example.minimarket.presentation.components.LoadingUI
import com.example.minimarket.presentation.components.ProductListUI

@Composable
fun ProductListScreen(
    viewModel: ProductViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    when (state) {
        is ProductListState.Loading -> LoadingUI()
        is ProductListState.Error -> ErrorUI()
        is ProductListState.Success -> {
            val products = (state as ProductListState.Success).products
            ProductListUI(products)
        }
    }
}