package com.example.fragmentexample

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.fragmentexample.databinding.FragmentStatisBinding // Sesuaikan dengan nama binding Anda

class StatisFragment : Fragment() {

    // Menggunakan View Binding untuk Fragment
    private var _binding: FragmentStatisBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Meng-inflate (menghubungkan) layout XML menggunakan View Binding
        _binding = FragmentStatisBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        // Menghapus referensi binding saat view dihancurkan untuk mencegah memory leak
        _binding = null
    }
}