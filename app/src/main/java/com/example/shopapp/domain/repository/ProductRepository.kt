package com.timur2010creator.shopapp.domain.repository

import com.timur2010creator.shopapp.domain.models.Product


interface ProductRepository {
    suspend fun getProducts(): List<Product>

    suspend fun getProductById(id: Int): Product
}