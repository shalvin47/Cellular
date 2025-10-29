package com.example.cellular


import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.cellular.adapter.PlansAdapter
import com.example.cellular.adapter.PromotionsAdapter
import com.example.cellular.databinding.ActivityMainBinding
import com.example.cellular.models.Plan
import com.example.cellular.models.Promotion
import com.example.cellular.viewmodel.UsageViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity(), PlansAdapter.PlanActionListener, PromotionsAdapter.PromoActionListener {

    private lateinit var binding: ActivityMainBinding
    private val vm: UsageViewModel by viewModels()

    private lateinit var plansAdapter: PlansAdapter
    private lateinit var promoAdapter: PromotionsAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerViews()
        observeViewModel()

        binding.tvTitle.setOnClickListener {
            vm.simulateUsageChange()
        }
    }

    private fun setupRecyclerViews() {
        promoAdapter = PromotionsAdapter(this)
        binding.rvPromotions.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.rvPromotions.adapter = promoAdapter

        plansAdapter = PlansAdapter(this)
        binding.rvPlans.layoutManager = LinearLayoutManager(this)
        binding.rvPlans.adapter = plansAdapter
    }

    private fun observeViewModel() {
        vm.usage.observe(this, Observer { usage ->
            // Update text and progress bars
            binding.tvData.text = "Data: ${usage.dataUsedGb} GB of ${usage.dataLimitGb} GB"
            val dataPct = if (usage.dataLimitGb > 0) ((usage.dataUsedGb / usage.dataLimitGb) * 100).toInt() else 0
            binding.progressData.progress = dataPct

            binding.tvMinutes.text = "Minutes: ${usage.minutesUsed} of ${usage.minutesLimit}"
            val minPct = if (usage.minutesLimit > 0) ((usage.minutesUsed * 100) / usage.minutesLimit) else 0
            binding.progressMinutes.progress = minPct

            binding.tvSms.text = "SMS: ${usage.smsUsed} of ${usage.smsLimit}"
            val smsPct = if (usage.smsLimit > 0) ((usage.smsUsed * 100) / usage.smsLimit) else 0
            binding.progressSms.progress = smsPct

            binding.tvRenewal.text = "Renewal Date: ${usage.renewalDate}"
        })

        vm.promotions.observe(this, Observer { promos ->
            promoAdapter.submitList(promos)
        })

        vm.plans.observe(this, Observer { plans ->
            plansAdapter.submitList(plans)
        })
    }

    override fun onSubscribe(plan: Plan) {
        Toast.makeText(this, "Subscribe clicked: ${plan.name}", Toast.LENGTH_SHORT).show()
    }

    override fun onPromoAction(promo: Promotion) {
        Toast.makeText(this, "${promo.actionLabel} -> ${promo.title}", Toast.LENGTH_SHORT).show()
    }
}
