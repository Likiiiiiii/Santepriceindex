package com.mindmatrix.santepriceindex.data.repository

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.mindmatrix.santepriceindex.data.model.MandiProduct
import com.mindmatrix.santepriceindex.data.model.PriceHistory
import com.mindmatrix.santepriceindex.data.model.PriceTrend
import java.text.SimpleDateFormat
import java.util.*

class MandiRepository(private val context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("sante_prefs", Context.MODE_PRIVATE)
    private val gson = Gson()
    private val dateFormat = SimpleDateFormat("dd-MM-yyyy", Locale.getDefault())

    fun getMockMandiProducts(): List<MandiProduct> {
        val r = Random()
        return listOf(
            MandiProduct("1","Onion","ಈರುಳ್ಳಿ","Vegetables","kg",28.0+r.nextInt(10),25.0,listOf(22.0,24.0,25.0,27.0,28.0,29.0,28.0),"🧅"),
            MandiProduct("2","Tomato","ಟೊಮಾಟೊ","Vegetables","kg",35.0+r.nextInt(15),40.0,listOf(45.0,42.0,40.0,38.0,35.0,33.0,35.0),"🍅"),
            MandiProduct("3","Potato","ಆಲೂಗಡ್ಡೆ","Vegetables","kg",22.0+r.nextInt(5),20.0,listOf(18.0,19.0,20.0,21.0,22.0,23.0,22.0),"🥔"),
            MandiProduct("4","Green Chili","ಹಸಿ ಮೆಣಸಿನಕಾಯಿ","Vegetables","kg",60.0+r.nextInt(20),55.0,listOf(50.0,52.0,55.0,58.0,60.0,65.0,60.0),"🌶️"),
            MandiProduct("5","Cabbage","ಎಲೆಕೋಸು","Vegetables","kg",18.0+r.nextInt(8),20.0,listOf(22.0,21.0,20.0,19.0,18.0,17.0,18.0),"🥬"),
            MandiProduct("6","Carrot","ಗಜ್ಜರಿ","Vegetables","kg",30.0+r.nextInt(10),28.0,listOf(25.0,26.0,28.0,29.0,30.0,32.0,30.0),"🥕"),
            MandiProduct("7","Brinjal","ಬದನೆಕಾಯಿ","Vegetables","kg",25.0+r.nextInt(8),22.0,listOf(20.0,21.0,22.0,23.0,25.0,26.0,25.0),"🍆"),
            MandiProduct("8","Banana","ಬಾಳೆಹಣ್ಣು","Fruits","dozen",45.0+r.nextInt(10),42.0,listOf(38.0,40.0,42.0,43.0,45.0,46.0,45.0),"🍌"),
            MandiProduct("9","Coconut","ತೆಂಗಿನಕಾಯಿ","Fruits","piece",20.0+r.nextInt(5),18.0,listOf(15.0,16.0,18.0,19.0,20.0,21.0,20.0),"🥥"),
            MandiProduct("10","Ginger","ಶುಂಠಿ","Spices","kg",120.0+r.nextInt(30),110.0,listOf(100.0,105.0,110.0,115.0,120.0,125.0,120.0),"🫚"),
            MandiProduct("11","Garlic","ಬೆಳ್ಳುಳ್ಳಿ","Spices","kg",90.0+r.nextInt(20),85.0,listOf(80.0,82.0,85.0,87.0,90.0,92.0,90.0),"🧄"),
            MandiProduct("12","Cucumber","ಸೌತೆಕಾಯಿ","Vegetables","kg",15.0+r.nextInt(5),14.0,listOf(12.0,13.0,14.0,14.0,15.0,16.0,15.0),"🥒")
        )
    }

    fun saveProducts(products: List<MandiProduct>) {
        prefs.edit().putString("cached_products", gson.toJson(products))
            .putLong("last_sync", System.currentTimeMillis()).apply()
    }

    fun getCachedProducts(): List<MandiProduct> {
        val json = prefs.getString("cached_products", null) ?: return emptyList()
        return try { gson.fromJson<List<MandiProduct>>(json, object : TypeToken<List<MandiProduct>>() {}.type) }
        catch (e: Exception) { emptyList() }
    }

    fun getLastSyncTime(): Long = prefs.getLong("last_sync", 0)

    fun getPriceHistory(productId: String): List<PriceHistory> {
        val history = mutableListOf<PriceHistory>()
        val cal = Calendar.getInstance()
        val product = getMockMandiProducts().find { it.id == productId } ?: return emptyList()
        var basePrice = product.todayPrice
        for (i in 30 downTo 0) {
            cal.add(Calendar.DAY_OF_YEAR, -1)
            basePrice *= (0.95 + Math.random() * 0.10)
            history.add(PriceHistory(productId, product.name, dateFormat.format(cal.time), (basePrice * 10).toLong() / 10.0))
        }
        return history.reversed()
    }

    fun getTrendPrediction(product: MandiProduct): String = when (product.trend) {
        PriceTrend.RISING -> "📈 ಬೆಲೆ ಏರುತ್ತಿದೆ\nPrice likely to RISE. Buy stock now!"
        PriceTrend.FALLING -> "📉 ಬೆಲೆ ಇಳಿಯುತ್ತಿದೆ\nPrice likely to FALL. Wait before buying."
        PriceTrend.STABLE -> "➡️ ಬೆಲೆ ಸ್ಥಿರ\nPrice is STABLE. Good time to sell!"
    }
}
