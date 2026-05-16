package com.mindmatrix.santepriceindex.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.mindmatrix.santepriceindex.R
import com.mindmatrix.santepriceindex.data.model.MandiProduct
import com.mindmatrix.santepriceindex.data.model.PriceTrend
import com.mindmatrix.santepriceindex.databinding.ItemProductCardBinding

class ProductAdapter(private val onItemClick: (MandiProduct) -> Unit) :
    ListAdapter<MandiProduct, ProductAdapter.ViewHolder>(DiffCallback()) {

    inner class ViewHolder(private val binding: ItemProductCardBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(product: MandiProduct) {
            binding.tvEmoji.text = product.iconEmoji
            binding.tvProductName.text = product.name
            binding.tvKannadaName.text = product.nameKannada
            binding.tvPrice.text = "₹${String.format("%.1f", product.todayPrice)}"
            binding.tvUnit.text = "/${product.unit}"
            val changeText = "${if (product.priceChange >= 0) "▲" else "▼"} ₹${String.format("%.1f", Math.abs(product.priceChange))}"
            binding.tvPriceChange.text = changeText
            val color = when (product.trend) {
                PriceTrend.RISING -> ContextCompat.getColor(binding.root.context, R.color.priceUp)
                PriceTrend.FALLING -> ContextCompat.getColor(binding.root.context, R.color.priceDown)
                PriceTrend.STABLE -> ContextCompat.getColor(binding.root.context, R.color.priceStable)
            }
            binding.tvPriceChange.setTextColor(color)
            binding.tvTrend.text = when (product.trend) {
                PriceTrend.RISING -> "📈 Rising"
                PriceTrend.FALLING -> "📉 Falling"
                PriceTrend.STABLE -> "➡️ Stable"
            }
            binding.root.setOnClickListener { onItemClick(product) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder =
        ViewHolder(ItemProductCardBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: ViewHolder, position: Int) = holder.bind(getItem(position))

    class DiffCallback : DiffUtil.ItemCallback<MandiProduct>() {
        override fun areItemsTheSame(old: MandiProduct, new: MandiProduct) = old.id == new.id
        override fun areContentsTheSame(old: MandiProduct, new: MandiProduct) = old == new
    }
}
