package com.example.cellular.repository


import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.cellular.models.Plan
import com.example.cellular.models.Promotion
import com.example.cellular.models.Usage
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MockRepository  @Inject constructor() {

    private val _usage = MutableLiveData<Usage>()
    val usage: LiveData<Usage> = _usage

    private val _promotions = MutableLiveData<List<Promotion>>()
    val promotions: LiveData<List<Promotion>> = _promotions

    private val _plans = MutableLiveData<List<Plan>>()
    val plans: LiveData<List<Plan>> = _plans

    init {
        _usage.value = Usage(
            dataUsedGb = 2.3,
            dataLimitGb = 5.0,
            minutesUsed = 340,
            minutesLimit = 1000,
            smsUsed = 120,
            smsLimit = 500,
            renewalDate = "Nov 1, 2025"
        )

        _promotions.value = listOf(
            Promotion("p1", "Super Saver 499", "Get extra 2GB on weekends", "Know More"),
            Promotion("p2", "Weekend Data Boost", "50% extra data for weekends", "Subscribe")
        )

        _plans.value = listOf(
            Plan("plan1", "Super 299", "₹299", "3GB/day", "1000", "100"),
            Plan("plan2", "Max 499", "₹499", "5GB/day", "Unlimited", "500"),
            Plan("plan3", "Power 799", "₹799", "10GB/day", "Unlimited", "1000")
        )
    }

    fun simulateUsageIncrease() {
        val current = _usage.value ?: return
        val newData = (current.dataUsedGb + 0.2).coerceAtMost(current.dataLimitGb)
        val newMinutes = (current.minutesUsed + 20).coerceAtMost(current.minutesLimit)
        val newSms = (current.smsUsed + 5).coerceAtMost(current.smsLimit)
        _usage.value = current.copy(dataUsedGb = newData, minutesUsed = newMinutes, smsUsed = newSms)
    }
}
