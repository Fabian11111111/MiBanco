package com.mibanca.com.data.repository

import com.mibanca.com.domain.model.PaymentModel
import kotlinx.coroutines.flow.Flow

interface PaymentRepository {
    fun getPayments(): Flow<List<PaymentModel>>
    fun addPayment(payment: PaymentModel)
}