package com.example.architechturestartercode.presentation.favproducts.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.architechturestartercode.data.product.ProductsRepository
import com.example.architechturestartercode.data.product.model.Product
import com.example.architechturestartercode.presentation.allproducts.viewmodel.ProductStates
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class FavProductsViewModel(
    private val repository: ProductsRepository
) : ViewModel() {
    class Factory(private val repository: ProductsRepository) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return FavProductsViewModel(repository) as T
        }
    }
    val favProducts: StateFlow<ProductStates> = repository.getAllFavProducts()
        .map { products -> ProductStates.Success(products) as ProductStates }
        .catch { e -> emit(ProductStates.Failure(e.message ?: "Error Fetching Favorites")) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = ProductStates.Loading
        )

    private val _deleteSuccess = MutableStateFlow(false)
    val deleteSuccess: StateFlow<Boolean> = _deleteSuccess

    fun deleteFromFav(product: Product) {
        viewModelScope.launch {
            try {
                repository.deleteProductFromFav(product)
                _deleteSuccess.value = true

            } catch (e: Exception) {
            }

        }
    }


}
