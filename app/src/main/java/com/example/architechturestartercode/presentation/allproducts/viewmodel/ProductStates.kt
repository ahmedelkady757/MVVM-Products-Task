package com.example.architechturestartercode.presentation.allproducts.viewmodel

import com.example.architechturestartercode.data.product.model.Product

sealed class ProductStates {
    data object Loading : ProductStates()
    data class Success(val products: List<Product>) : ProductStates()
    data class Failure(val errorMessage: String) : ProductStates()
}
