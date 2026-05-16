package com.mindmatrix.santepriceindex.data.model

data class ProfitCalculation(
    val productName: String = "", val purchasePrice: Double = 0.0,
    val quantityKg: Double = 1.0, val transportCost: Double = 0.0,
    val wastagePercent: Double = 5.0, val desiredProfitMargin: Double = 20.0
) {
    val totalPurchaseCost: Double get() = purchasePrice * quantityKg
    val wastageAmount: Double get() = totalPurchaseCost * (wastagePercent / 100)
    val totalCost: Double get() = totalPurchaseCost + transportCost + wastageAmount
    val effectiveQuantity: Double get() = quantityKg * (1 - wastagePercent / 100)
    val costPerKg: Double get() = if (effectiveQuantity > 0) totalCost / effectiveQuantity else 0.0
    val suggestedSellingPrice: Double get() = costPerKg * (1 + desiredProfitMargin / 100)
    val grossSales: Double get() = suggestedSellingPrice * effectiveQuantity
    val netProfit: Double get() = grossSales - totalCost
}
