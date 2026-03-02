package com.example.architechturestartercode.data.product.datasource.local

import android.content.Context
import com.example.architechturestartercode.data.db.AppDatabase
import com.example.architechturestartercode.data.product.model.Product
import kotlinx.coroutines.flow.Flow

class ProductsLocalDataSource(context: Context) {
    private val productsDao: ProductsDao = AppDatabase.getInstance(context).productsDao()

    suspend fun insertProduct(product: Product) {
        productsDao.insertProduct(product)
    }

    suspend fun deleteProduct(product: Product) {
        productsDao.deleteProduct(product)
    }

    fun getAllProducts(): Flow<List<Product>> {
        return productsDao.getAllProducts()
    }
}
