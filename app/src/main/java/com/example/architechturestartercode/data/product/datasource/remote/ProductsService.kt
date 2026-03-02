package com.example.architechturestartercode.data.product.datasource.remote

import com.example.architechturestartercode.data.product.model.ProductResponse
import retrofit2.Call
import retrofit2.http.GET

interface ProductsService {
    @GET("products")
   suspend fun getProducts(): ProductResponse
}
