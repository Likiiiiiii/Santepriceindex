package com.mindmatrix.santepriceindex.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.mindmatrix.santepriceindex.data.model.MandiProduct
import com.mindmatrix.santepriceindex.data.model.PriceTrend
import com.mindmatrix.santepriceindex.databinding.ItemPriceBoardBinding

class PriceBoardAdapter(private val products: List<MandiProduct>) :
    RecyclerView.Adapter<PriceBoardAdapter.ViewHolder>() {

    inner class ViewHolder(private val binding: ItemPriceBoardBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(product: MandiProduct) {
            binding.tvBoardEmoji.text = product.iconEmoji
            binding.tvBoardName.text = product.name
            binding.tvBoardKannada.text = product.nameKannada
            binding.tvBoardPrice.text = "₹${String.format("%.0f", product.todayPrice)}"
            binding.tvBoardUnit.text = "per ${product.unit}"
            binding.tvBoardTrend.text = when (product.trend) {
                PriceTrend.RISING -> "↑"
                PriceTrend.FALLING -> "↓"
                PriceTrend.STABLE -> "→"
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder =
        ViewHolder(ItemPriceBoardBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: ViewHolder, position: Int) = holder.bind(products[position])
    override fun getItemCount() = products.size
}
