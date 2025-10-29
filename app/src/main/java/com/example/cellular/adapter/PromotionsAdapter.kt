package com.example.cellular.adapter

import com.example.cellular.databinding.ItemPromotionBinding
import com.example.cellular.models.Promotion


import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView


class PromotionsAdapter(
    private val listener: PromoActionListener
) : ListAdapter<Promotion, PromotionsAdapter.PromoViewHolder>(PromoDiff()) {

    interface PromoActionListener {
        fun onPromoAction(promo: Promotion)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PromoViewHolder {
        val binding = ItemPromotionBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PromoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PromoViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class PromoViewHolder(private val binding: ItemPromotionBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(promo: Promotion) {
            binding.tvPromoTitle.text = promo.title
            binding.tvPromoDesc.text = promo.description
            binding.btnPromoAction.text = promo.actionLabel
            binding.btnPromoAction.setOnClickListener { listener.onPromoAction(promo) }
        }
    }

    class PromoDiff : DiffUtil.ItemCallback<Promotion>() {
        override fun areItemsTheSame(oldItem: Promotion, newItem: Promotion): Boolean = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Promotion, newItem: Promotion): Boolean = oldItem == newItem
    }
}
