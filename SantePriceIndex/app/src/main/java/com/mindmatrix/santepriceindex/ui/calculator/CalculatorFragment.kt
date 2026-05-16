package com.mindmatrix.santepriceindex.ui.calculator

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.*
import androidx.fragment.app.Fragment
import com.mindmatrix.santepriceindex.data.model.ProfitCalculation
import com.mindmatrix.santepriceindex.databinding.FragmentCalculatorBinding

class CalculatorFragment : Fragment() {
    private var _binding: FragmentCalculatorBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentCalculatorBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val watcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) { calculate() }
        }
        binding.etPurchasePrice.addTextChangedListener(watcher)
        binding.etQuantity.addTextChangedListener(watcher)
        binding.etTransportCost.addTextChangedListener(watcher)
        binding.etWastage.addTextChangedListener(watcher)
        binding.etProfitMargin.addTextChangedListener(watcher)
        binding.btnCalculate.setOnClickListener { calculate() }
        binding.btnReset.setOnClickListener { resetFields() }
    }

    private fun calculate() {
        val purchasePrice = binding.etPurchasePrice.text.toString().toDoubleOrNull() ?: return
        val quantity = binding.etQuantity.text.toString().toDoubleOrNull() ?: 1.0
        val transport = binding.etTransportCost.text.toString().toDoubleOrNull() ?: 0.0
        val wastage = binding.etWastage.text.toString().toDoubleOrNull() ?: 5.0
        val margin = binding.etProfitMargin.text.toString().toDoubleOrNull() ?: 20.0
        val calc = ProfitCalculation(
            productName = binding.etProductName.text.toString(),
            purchasePrice = purchasePrice, quantityKg = quantity,
            transportCost = transport, wastagePercent = wastage, desiredProfitMargin = margin
        )
        binding.tvTotalCost.text = "₹${String.format("%.2f", calc.totalCost)}"
        binding.tvCostPerKg.text = "₹${String.format("%.2f", calc.costPerKg)}/kg"
        binding.tvSuggestedPrice.text = "₹${String.format("%.2f", calc.suggestedSellingPrice)}/kg"
        binding.tvGrossSales.text = "₹${String.format("%.2f", calc.grossSales)}"
        binding.tvNetProfit.text = "₹${String.format("%.2f", calc.netProfit)}"
        binding.tvEffectiveQty.text = "${String.format("%.2f", calc.effectiveQuantity)} kg"
        binding.cardResult.visibility = View.VISIBLE
        val advice = when {
            calc.netProfit < 0 -> "⚠️ LOSS! Increase price or reduce costs"
            calc.netProfit < calc.totalCost * 0.1 -> "⚡ Low profit. Consider ₹${String.format("%.1f", calc.suggestedSellingPrice + 5)}/kg"
            else -> "✅ Good margin! Sell at ₹${String.format("%.1f", calc.suggestedSellingPrice)}/kg"
        }
        binding.tvAdvice.text = advice
    }

    private fun resetFields() {
        binding.etProductName.setText("")
        binding.etPurchasePrice.setText("")
        binding.etQuantity.setText("1")
        binding.etTransportCost.setText("0")
        binding.etWastage.setText("5")
        binding.etProfitMargin.setText("20")
        binding.cardResult.visibility = View.GONE
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
