package com.mindmatrix.santepriceindex.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.mindmatrix.santepriceindex.data.model.PriceHistory
import com.mindmatrix.santepriceindex.databinding.ItemHistoryBinding

class HistoryAdapter : ListAdapter<PriceHistory, HistoryAdapter.ViewHolder>(DiffCallback()) {
    inner class ViewHolder(private val binding: ItemHistoryBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: PriceHistory) {
            binding.tvHistoryDate.text = item.date
            binding.tvHistoryPrice.text = "₹${String.format("%.1f", item.price)}"
        }
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder =
        ViewHolder(ItemHistoryBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    override fun onBindViewHolder(holder: ViewHolder, position: Int) = holder.bind(getItem(position))
    class DiffCallback : DiffUtil.ItemCallback<PriceHistory>() {
        override fun areItemsTheSame(a: PriceHistory, b: PriceHistory) = a.timestamp == b.timestamp
        override fun areContentsTheSame(a: PriceHistory, b: PriceHistory) = a == b
    }
}
