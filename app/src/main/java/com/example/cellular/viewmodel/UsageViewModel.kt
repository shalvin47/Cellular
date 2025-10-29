package com.example.cellular.viewmodel


import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.example.cellular.models.Plan
import com.example.cellular.models.Promotion
import com.example.cellular.models.Usage
import com.example.cellular.repository.MockRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class UsageViewModel @Inject constructor(
    private val repository: MockRepository
) : ViewModel(){

    val usage: LiveData<Usage> = repository.usage
    val promotions: LiveData<List<Promotion>> = repository.promotions
    val plans: LiveData<List<Plan>> = repository.plans

    fun simulateUsageChange() {
        repository.simulateUsageIncrease()
    }
}
