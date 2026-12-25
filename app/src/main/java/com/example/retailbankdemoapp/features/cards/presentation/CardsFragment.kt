package com.example.retailbankdemoapp.features.cards.presentation

import androidx.fragment.app.viewModels
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.retailbankdemoapp.R
import com.example.retailbankdemoapp.databinding.FragmentCardsBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class CardsFragment : Fragment() {

    companion object {
        fun newInstance() = CardsFragment()
    }

    private val viewModel: CardsViewModel by viewModels()

    private var _binding: FragmentCardsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCardsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)



        binding.tvPlaceholderTitle.text =
            arguments?.getString("title") ?: "Coming Soon"

        binding.tvPlaceholderMessage.text =
            "This feature will be available soon."
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }
}