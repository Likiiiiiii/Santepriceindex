package com.mindmatrix.santepriceindex.ui.dashboard

import android.content.Intent
import android.os.Bundle
import android.view.*
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import com.mindmatrix.santepriceindex.adapters.ProductAdapter
import com.mindmatrix.santepriceindex.databinding.FragmentDashboardBinding
import com.mindmatrix.santepriceindex.ui.priceboard.PriceBoardActivity
import java.text.SimpleDateFormat
import java.util.*

class DashboardFragment : Fragment() {
    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: DashboardViewModel
    private lateinit var adapter: ProductAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(this)[DashboardViewModel::class.java]
        viewModel.init(requireContext())
        adapter = ProductAdapter { product ->
            Toast.makeText(context, "${product.iconEmoji} ${product.name} (${product.nameKannada})\nToday: ₹${String.format("%.1f",product.todayPrice)}/${product.unit}\nChange: ${if(product.priceChange>=0)"+" else ""}${String.format("%.1f",product.priceChange)}", Toast.LENGTH_LONG).show()
        }
        binding.rvProducts.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.rvProducts.adapter = adapter
        binding.tvLastUpdated.text = "Last sync: ${SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault()).format(Date())}"
        viewModel.products.observe(viewLifecycleOwner) { products ->
            adapter.submitList(products)
            binding.tvTotalProducts.text = "${products.size} ಉತ್ಪನ್ನಗಳು / Products"
        }
        binding.btnRefresh.setOnClickListener {
            viewModel.refreshPrices()
            Toast.makeText(context, "✅ Prices Refreshed!", Toast.LENGTH_SHORT).show()
        }
        binding.btnPriceBoard.setOnClickListener {
            val items = viewModel.products.value?.map { "${it.iconEmoji} ${it.name}: ₹${String.format("%.1f",it.todayPrice)}/${it.unit}" }?.toTypedArray()
            startActivity(Intent(requireContext(), PriceBoardActivity::class.java).apply { putExtra("products", items) })
        }
        binding.swipeRefresh.setOnRefreshListener {
            viewModel.refreshPrices()
            binding.swipeRefresh.isRefreshing = false
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
