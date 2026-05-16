package com.mindmatrix.santepriceindex.data.model

data class PriceHistory(
    val productId: String = "", val productName: String = "",
    val date: String = "", val price: Double = 0.0,
    val timestamp: Long = System.currentTimeMillis()
)
