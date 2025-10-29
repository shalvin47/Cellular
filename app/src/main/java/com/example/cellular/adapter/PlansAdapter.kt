package com.example.cellular.adapter


import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.cellular.databinding.ItemPlanBinding
import com.example.cellular.models.Plan


class PlansAdapter(
    private val listener: PlanActionListener
) : ListAdapter<Plan, PlansAdapter.PlanViewHolder>(PlanDiff()) {

    interface PlanActionListener {
        fun onSubscribe(plan: Plan)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PlanViewHolder {
        val binding = ItemPlanBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PlanViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PlanViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class PlanViewHolder(private val binding: ItemPlanBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(plan: Plan) {
            binding.tvPlanName.text = plan.name
            binding.tvPlanDetails.text = "${plan.data} • ${plan.minutes}m • ${plan.sms}SMS"
            binding.tvPrice.text = plan.price
            binding.btnSubscribe.setOnClickListener { listener.onSubscribe(plan) }
        }
    }

    class PlanDiff : DiffUtil.ItemCallback<Plan>() {
        override fun areItemsTheSame(oldItem: Plan, newItem: Plan): Boolean = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Plan, newItem: Plan): Boolean = oldItem == newItem
    }
}
