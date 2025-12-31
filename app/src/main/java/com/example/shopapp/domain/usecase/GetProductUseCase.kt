package com.timur2010creator.shopapp.domain.usecase

import com.timur2010creator.shopapp.domain.repository.ProductRepository


class GetProductUseCase(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(id: Int) = repository.getProductById(id)
}