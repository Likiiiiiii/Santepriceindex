package com.mindmatrix.santepriceindex.ui.dashboard

import android.content.Context
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.mindmatrix.santepriceindex.data.model.MandiProduct
import com.mindmatrix.santepriceindex.data.repository.MandiRepository

class DashboardViewModel : ViewModel() {
    val products = MutableLiveData<List<MandiProduct>>()
    private lateinit var repository: MandiRepository

    fun init(context: Context) {
        repository = MandiRepository(context)
        loadProducts()
    }

    private fun loadProducts() {
        val cached = repository.getCachedProducts()
        val data = if (cached.isNotEmpty()) cached else repository.getMockMandiProducts()
        repository.saveProducts(data)
        products.value = data
    }

    fun refreshPrices() {
        val fresh = repository.getMockMandiProducts()
        repository.saveProducts(fresh)
        products.value = fresh
    }
}
