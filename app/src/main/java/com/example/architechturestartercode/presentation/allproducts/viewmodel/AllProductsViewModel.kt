package com.example.architechturestartercode.presentation.allproducts.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.architechturestartercode.data.product.ProductsRepository
import com.example.architechturestartercode.data.product.model.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.io.IOException

class AllProductsViewModel(
    private val repository: ProductsRepository
) : ViewModel() {
    class Factory(private val repository: ProductsRepository) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return AllProductsViewModel(repository) as T
        }
    }
    private val _productsState = MutableStateFlow<ProductStates>(ProductStates.Loading)
    val productsState: StateFlow<ProductStates> = _productsState

    private val _addSuccess = MutableStateFlow(false)
    val addSuccess: StateFlow<Boolean> = _addSuccess

    init {
        getAllProducts()
    }

    fun getAllProducts() {
        viewModelScope.launch {
            try {
                _productsState.value = ProductStates.Loading

                val result = repository.getAllProducts()

                _productsState.value = ProductStates.Success(result.products)

            } catch (e: Exception) {
                _productsState.value = ProductStates.Failure(e.message ?: "Error Fetching Products")
            }
        }
    }

    fun addToFav(product: Product) {
        viewModelScope.launch {
            repository.insertProductToFav(product)
            _addSuccess.value = true
        }
    }


}
