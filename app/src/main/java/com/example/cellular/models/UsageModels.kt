package com.example.cellular.models

data class Usage(
    val dataUsedGb: Double,
    val dataLimitGb: Double,
    val minutesUsed: Int,
    val minutesLimit: Int,
    val smsUsed: Int,
    val smsLimit: Int,
    val renewalDate: String
)

data class Promotion(
    val id: String,
    val title: String,
    val description: String,
    val actionLabel: String = "Know More"
)

data class Plan(
    val id: String,
    val name: String,
    val price: String,
    val data: String,
    val minutes: String,
    val sms: String
)