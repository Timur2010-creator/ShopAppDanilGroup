package com.timur2010creator.shopapp.ui.di


import com.timur2010creator.shopapp.ui.fragment.product_cart.viewmodel.ProductCartViewModel
import com.timur2010creator.shopapp.ui.fragment.product_details.viewmodel.ProductDetailsViewModel
import com.timur2010creator.shopapp.ui.fragment.product_list.viewmodel.ProductListViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val uiModule = module {
    viewModel { ProductListViewModel(getProductsUseCase = get(), cartRepository = get()) }
    viewModel { (productId: Int) ->
        ProductDetailsViewModel(productId = productId, getProductUseCase = get())
    }
    viewModel { ProductCartViewModel(get()) }


}