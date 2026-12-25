package com.example.retailbankdemoapp.features.home.account_details

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.navGraphViewModels
import com.example.retailbankdemoapp.databinding.FragmentAccountDetailsBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import com.example.retailbankdemoapp.R

@AndroidEntryPoint
class AccountDetailsFragment : Fragment() {

    private var _binding: FragmentAccountDetailsBinding? = null
    private val binding get() = _binding!!

    private val viewModel: AccountDetailsViewModel
            by navGraphViewModels(R.id.nav_graph) {
                defaultViewModelProviderFactory
            }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentAccountDetailsBinding.inflate(
            inflater,
            container,
            false
        )

        return binding.root
    }

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        observeUiState()
    }

    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(
                Lifecycle.State.STARTED
            ) {
                viewModel.uiState.collect { state ->
                    renderUi(state)
                }
            }
        }
    }

    private fun renderUi(state: AccountDetailsUiState) {

        binding.progressBar.isVisible = state.isLoading

        binding.accountContentGroup.isVisible =
            !state.isLoading && state.account != null

        binding.tvAccountError.isVisible =
            !state.isLoading && state.error != null

        binding.tvAccountError.text = state.error.orEmpty()

        state.account?.let { account ->
            binding.tvAccountType.text = account.accountType
            binding.tvAccountNumber.text = account.accountNumber
            binding.tvAccountBalance.text = account.balance
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}