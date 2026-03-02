package com.example.architechturestartercode.data.network

import com.example.architechturestartercode.data.product.datasource.remote.ProductsService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object Network {

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl("https://dummyjson.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val productsService: ProductsService by lazy {
        retrofit.create(ProductsService::class.java)
    }
}
