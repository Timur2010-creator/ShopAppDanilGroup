package com.timur2010creator.shopapp.domain.usecase

import com.timur2010creator.shopapp.domain.repository.ProductRepository


class GetProductsUseCase(
    private val repository: ProductRepository
) {
    suspend operator fun invoke() = repository.getProducts()
}