package com.mindmatrix.santepriceindex.ui.settings

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.view.*
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.mindmatrix.santepriceindex.databinding.FragmentSettingsBinding

class SettingsFragment : Fragment() {
    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!
    private lateinit var prefs: SharedPreferences

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        prefs = requireContext().getSharedPreferences("sante_prefs", Context.MODE_PRIVATE)
        binding.etVendorName.setText(prefs.getString("vendor_name", ""))
        binding.etMarketName.setText(prefs.getString("market_name", ""))
        binding.switchKannada.isChecked = prefs.getBoolean("kannada_mode", true)
        binding.switchNotifications.isChecked = prefs.getBoolean("notifications", true)
        binding.btnSave.setOnClickListener {
            prefs.edit()
                .putString("vendor_name", binding.etVendorName.text.toString())
                .putString("market_name", binding.etMarketName.text.toString())
                .putBoolean("kannada_mode", binding.switchKannada.isChecked)
                .putBoolean("notifications", binding.switchNotifications.isChecked)
                .apply()
            Toast.makeText(context, "✅ Settings Saved! / ಉಳಿಸಲಾಗಿದೆ!", Toast.LENGTH_SHORT).show()
        }
        binding.tvVersion.text = "Sante Price Index v1.0\nMindMatrix VTU Internship Program"
    }
    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
