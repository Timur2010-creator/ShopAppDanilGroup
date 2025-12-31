package com.timur2010creator.shopapp.domain.models

data class CartItem (
    val product: Product,
    val quantity: Int = 1
)