package com.example.architechturestartercode.data.product

import android.content.Context
import com.example.architechturestartercode.data.product.datasource.local.ProductsLocalDataSource
import com.example.architechturestartercode.data.product.datasource.remote.ProductsRemoteDataSource
import com.example.architechturestartercode.data.product.model.Product

class ProductsRepository(context: Context) {
    private val remoteDataSource = ProductsRemoteDataSource()
    private val localDataSource = ProductsLocalDataSource(context)

    suspend fun getAllProducts() = remoteDataSource.getProducts()

    suspend fun insertProductToFav(product: Product) = localDataSource.insertProduct(product)


    suspend fun deleteProductFromFav(product: Product) = localDataSource.deleteProduct(product)


    fun getAllFavProducts() = localDataSource.getAllProducts()

}
