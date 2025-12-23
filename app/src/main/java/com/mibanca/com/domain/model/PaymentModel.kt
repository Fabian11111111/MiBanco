package com.mibanca.com.domain.model

data class PaymentModel(
    val fromCard: String,
    val toCard: String,
    val recipient: String,
    val reason: String,
    val date: String,
    val time: String,
    val location: String
)
