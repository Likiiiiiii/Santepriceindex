package com.mindmatrix.santepriceindex.ui.history

import android.os.Bundle
import android.view.*
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.mindmatrix.santepriceindex.adapters.HistoryAdapter
import com.mindmatrix.santepriceindex.databinding.FragmentHistoryBinding
import com.mindmatrix.santepriceindex.data.repository.MandiRepository

class HistoryFragment : Fragment() {
    private var _binding: FragmentHistoryBinding? = null
    private val binding get() = _binding!!
    private lateinit var repository: MandiRepository
    private lateinit var historyAdapter: HistoryAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHistoryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        repository = MandiRepository(requireContext())
        val products = repository.getMockMandiProducts()
        historyAdapter = HistoryAdapter()
        binding.rvHistory.layoutManager = LinearLayoutManager(requireContext())
        binding.rvHistory.adapter = historyAdapter
        val names = products.map { "${it.iconEmoji} ${it.name}" }
        val spinnerAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, names)
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerProduct.adapter = spinnerAdapter
        binding.spinnerProduct.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(p: AdapterView<*>?, v: View?, pos: Int, id: Long) {
                val history = repository.getPriceHistory(products[pos].id)
                historyAdapter.submitList(history.reversed())
                binding.tvAvgPrice.text = "Avg: ₹${String.format("%.1f", history.map{it.price}.average())}"
                binding.tvMinPrice.text = "Min: ₹${String.format("%.1f", history.minOfOrNull{it.price}?:0.0)}"
                binding.tvMaxPrice.text = "Max: ₹${String.format("%.1f", history.maxOfOrNull{it.price}?:0.0)}"
            }
            override fun onNothingSelected(p: AdapterView<*>?) {}
        }
        repository.getMockMandiProducts().firstOrNull()?.let {
            val history = repository.getPriceHistory(it.id)
            historyAdapter.submitList(history.reversed())
        }
    }
    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
