package com.example.architechturestartercode.data.product.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName

@Entity(tableName = "products")
data class Product(

    @field:SerializedName("thumbnail")
    val thumbnail: String? = null,


    @field:SerializedName("title")
    val title: String? = null,

    @PrimaryKey
    @field:SerializedName("id")
    val id: Int = 0,


    @field:SerializedName("category")
    val category: String? = null,

    @field:SerializedName("brand")
    val brand: String? = null
)
