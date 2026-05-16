package com.mindmatrix.santepriceindex.data.model

data class MandiProduct(
    val id: String = "", val name: String = "", val nameKannada: String = "",
    val category: String = "", val unit: String = "kg",
    val todayPrice: Double = 0.0, val yesterdayPrice: Double = 0.0,
    val weeklyPrices: List<Double> = emptyList(), val iconEmoji: String = "🥬",
    val lastUpdated: Long = System.currentTimeMillis()
) {
    val priceChange: Double get() = todayPrice - yesterdayPrice
    val priceChangePercent: Double get() = if (yesterdayPrice > 0) (priceChange / yesterdayPrice) * 100 else 0.0
    val trend: PriceTrend get() = when {
        priceChangePercent > 3 -> PriceTrend.RISING
        priceChangePercent < -3 -> PriceTrend.FALLING
        else -> PriceTrend.STABLE
    }
}
enum class PriceTrend { RISING, FALLING, STABLE }
