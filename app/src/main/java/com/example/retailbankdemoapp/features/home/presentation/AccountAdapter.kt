package com.example.retailbankdemoapp.features.home.presentation

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.retailbankdemoapp.core.common.toMaskedAccountNumber
import com.example.retailbankdemoapp.databinding.ItemAccountBinding
import com.example.retailbankdemoapp.core.domain.model.BankAccount

class AccountAdapter(
    private val onAccountClick: (BankAccount) -> Unit
) : ListAdapter<BankAccount, AccountAdapter.AccountViewHolder>(
    DiffCallback()
) {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): AccountViewHolder {

        val binding = ItemAccountBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return AccountViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: AccountViewHolder,
        position: Int
    ) {
        val account = getItem(position)

        holder.bind(account)

        holder.itemView.setOnClickListener {
            onAccountClick(account)
        }
    }

    class AccountViewHolder(
        private val binding: ItemAccountBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(account: BankAccount) {

            binding.tvAccountType.text = account.accountType

            binding.tvAccountNumber.text = account.accountNumber.toMaskedAccountNumber()

            binding.tvBalance.text = account.balance
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<BankAccount>() {

        override fun areItemsTheSame(
            oldItem: BankAccount,
            newItem: BankAccount
        ): Boolean {
            return oldItem.accountNumber == newItem.accountNumber
        }

        override fun areContentsTheSame(
            oldItem: BankAccount,
            newItem: BankAccount
        ): Boolean {
            return oldItem == newItem
        }
    }
}
