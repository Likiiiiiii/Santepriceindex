package com.mindmatrix.santepriceindex.ui.trends

import android.os.Bundle
import android.view.*
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.*
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter
import com.mindmatrix.santepriceindex.databinding.FragmentTrendsBinding
import com.mindmatrix.santepriceindex.data.repository.MandiRepository
import androidx.core.content.ContextCompat
import com.mindmatrix.santepriceindex.R
import com.github.mikephil.charting.utils.ColorTemplate

class TrendsFragment : Fragment() {
    private var _binding: FragmentTrendsBinding? = null
    private val binding get() = _binding!!
    private lateinit var repository: MandiRepository

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentTrendsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        repository = MandiRepository(requireContext())
        val products = repository.getMockMandiProducts()
        val productNames = products.map { "${it.iconEmoji} ${it.name}" }
        val spinnerAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, productNames)
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerProduct.adapter = spinnerAdapter
        binding.spinnerProduct.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, v: View?, pos: Int, id: Long) {
                loadChartForProduct(products[pos].id)
                binding.tvPrediction.text = repository.getTrendPrediction(products[pos])
                val p = products[pos]
                val change = String.format("%.1f", p.priceChangePercent)
                binding.tvChangeInfo.text = "Change: ${if(p.priceChange>=0)"↑" else "↓"} ${String.format("%.1f",Math.abs(p.priceChange))} (${change}%)"
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
        loadChartForProduct(products[0].id)
        binding.tvPrediction.text = repository.getTrendPrediction(products[0])
    }

    private fun loadChartForProduct(productId: String) {
        val history = repository.getPriceHistory(productId)
        val entries = history.takeLast(14).mapIndexed { i, h -> Entry(i.toFloat(), h.price.toFloat()) }
        val labels = history.takeLast(14).map { it.date.substring(0,5) }
        val dataSet = LineDataSet(entries, "Price (₹/kg)").apply {
            color = ColorTemplate.MATERIAL_COLORS[0]
            setCircleColor(ColorTemplate.MATERIAL_COLORS[0])
            lineWidth = 2f; circleRadius = 4f; valueTextSize = 10f
            mode = LineDataSet.Mode.CUBIC_BEZIER
            setDrawFilled(true)
        }
        binding.lineChart.apply {
            data = LineData(dataSet)
            xAxis.apply {
                position = XAxis.XAxisPosition.BOTTOM
                valueFormatter = IndexAxisValueFormatter(labels)
                granularity = 1f; labelRotationAngle = -30f; textSize = 9f
            }
            axisRight.isEnabled = false
            description.text = "7-Day Price Trend"
            animateX(1000); invalidate()
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
