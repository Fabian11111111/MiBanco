package com.mibanca.com.domain.repository

import com.mibanca.com.domain.model.CardModel
import com.mibanca.com.domain.model.PaymentModel
import kotlinx.coroutines.flow.Flow

interface BancaRepository {

    fun login(user: String, password: String): Boolean

    fun getCards(): Flow<List<CardModel>>

    fun addCard(card: CardModel)

    fun makePayment(payment: PaymentModel)

    fun getPayments(): Flow<List<PaymentModel>>

    fun clearCards()
    fun clearPayments()
}