package com.example.retailbankdemoapp.features.home.presentation

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.navigation.navGraphViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.retailbankdemoapp.R
import com.example.retailbankdemoapp.databinding.FragmentHomeBinding
import com.example.retailbankdemoapp.features.home.account_details.AccountDetailsViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class HomeFragment : Fragment() {

    companion object {
        fun newInstance() = HomeFragment()
    }

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private val viewModel: HomeViewModel by activityViewModels()
    private lateinit var accountAdapter: AccountAdapter

    private val accountDetailsViewModel: AccountDetailsViewModel
            by navGraphViewModels(R.id.nav_graph) {
                defaultViewModelProviderFactory
            }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupListeners()
        setupSwipeRefresh()
        observeUiState()
    }

    private fun setupRecyclerView() {

        accountAdapter = AccountAdapter { account ->

            accountDetailsViewModel.setAccount(account)

            findNavController().navigate(
                R.id.action_homeFrag_to_accountDetailsFrag
            )
        }

        binding.rvAccounts.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = accountAdapter
        }
    }

    private fun setupListeners() {

        binding.btnRetry.setOnClickListener {
            viewModel.retry()
        }
    }

    private fun setupSwipeRefresh() {

        binding.swipeRefreshLayout.setColorSchemeResources(
            R.color.bank_primary,
            R.color.bank_secondary
        )

        binding.swipeRefreshLayout.setOnRefreshListener {
            viewModel.retry()
        }
    }


    private fun observeUiState() {

        viewLifecycleOwner.lifecycleScope.launch {

            viewLifecycleOwner.repeatOnLifecycle(
                Lifecycle.State.STARTED
            ) {

                viewModel.uiState.collect { state ->

                    val hasCustomer = state.customer != null

                    // Initial loading indicator
                    binding.progressBar.visibility =
                        if (state.isLoading && !hasCustomer) {
                            View.VISIBLE
                        } else {
                            View.GONE
                        }

                    // Pull-to-refresh indicator
                    binding.swipeRefreshLayout.isRefreshing =
                        state.isLoading && hasCustomer

                    // Show error for both initial load and refresh failure
                    binding.layoutError.visibility =
                        if (state.errorMessage != null) {
                            View.VISIBLE
                        } else {
                            View.GONE
                        }

                    binding.tvError.text = state.errorMessage

                    // Preserve previously loaded customer details
                    binding.layoutCustomer.visibility =
                        if (hasCustomer) {
                            View.VISIBLE
                        } else {
                            View.GONE
                        }

                    state.customer?.let { customer ->

                        binding.tvWelcome.text =
                            "Welcome, ${customer.name}"

                        binding.tvCustomerName.text =
                            customer.name

                        binding.tvUsername.text =
                            "@${customer.username}"

                        binding.tvEmail.text =
                            customer.email
                    }

                    accountAdapter.submitList(state.accounts)
                }
            }
        }
    }


    override fun onDestroyView() {
        binding.rvAccounts.adapter = null
        _binding = null
        super.onDestroyView()
    }
}