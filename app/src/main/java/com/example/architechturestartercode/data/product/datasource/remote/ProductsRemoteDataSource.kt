package com.example.architechturestartercode.data.product.datasource.remote

import com.example.architechturestartercode.data.network.Network
import com.example.architechturestartercode.data.product.model.ProductResponse
import java.io.IOException

class ProductsRemoteDataSource {
    private val productsService: ProductsService = Network.productsService

    suspend fun getProducts(): ProductResponse {
        try {
            return productsService.getProducts()
        } catch (e: Exception) {
            throw Exception(e.message)
        }
    }
}

