package com.timur2010creator.shopapp.domain.di


import com.timur2010creator.shopapp.domain.usecase.GetProductUseCase
import com.timur2010creator.shopapp.domain.usecase.GetProductsUseCase
import com.timur2010creator.shopapp.ui.fragment.product_details.viewmodel.ProductDetailsViewModel

import org.koin.dsl.module

val domainModule = module {
    factory { GetProductsUseCase(repository = get()) }
    factory { GetProductUseCase(repository = get())}


}