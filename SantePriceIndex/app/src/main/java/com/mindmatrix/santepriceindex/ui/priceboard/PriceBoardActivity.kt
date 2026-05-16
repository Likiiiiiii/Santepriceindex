package com.mindmatrix.santepriceindex.ui.priceboard

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.WindowManager
import androidx.appcompat.app.AppCompatActivity
import com.mindmatrix.santepriceindex.adapters.PriceBoardAdapter
import com.mindmatrix.santepriceindex.databinding.ActivityPriceBoardBinding
import com.mindmatrix.santepriceindex.data.repository.MandiRepository
import java.text.SimpleDateFormat
import java.util.*

class PriceBoardActivity : AppCompatActivity() {
    private lateinit var binding: ActivityPriceBoardBinding
    private val handler = Handler(Looper.getMainLooper())
    private var currentIndex = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPriceBoardBinding.inflate(layoutInflater)
        setContentView(binding.root)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        supportActionBar?.hide()

        val repo = MandiRepository(this)
        val products = repo.getCachedProducts().ifEmpty { repo.getMockMandiProducts() }
        val adapter = PriceBoardAdapter(products)
        binding.rvPriceBoard.adapter = adapter
        binding.tvMarketDate.text = SimpleDateFormat("EEEE, dd MMMM yyyy", Locale.getDefault()).format(Date())
        binding.tvMarketName.text = "🏪 ಸಂತೆ ಬೆಲೆ ಪಟ್ಟಿ / Sante Price List"

        // Auto-scroll ticker
        val tickerItems = products.map { "${it.iconEmoji} ${it.name}: ₹${String.format("%.1f",it.todayPrice)}/${it.unit}  |  " }
        binding.tvTicker.text = tickerItems.joinToString("")

        binding.btnClose.setOnClickListener { finish() }
        binding.btnFullscreen.setOnClickListener {
            if (supportActionBar?.isShowing == true) {
                supportActionBar?.hide()
                window.addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN)
            } else {
                supportActionBar?.show()
                window.clearFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN)
            }
        }
    }
}
