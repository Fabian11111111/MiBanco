package com.mibanca.com.data.repository

import com.mibanca.com.data.datasource.AuthDataSource
import com.mibanca.com.data.local.FakeLocalDataSource
import com.mibanca.com.domain.model.CardModel
import com.mibanca.com.domain.model.PaymentModel
import com.mibanca.com.domain.repository.BancaRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class BancaRepositoryImpl @Inject constructor() : BancaRepository {
    private val _cards = MutableStateFlow<List<CardModel>>(emptyList())
    private val _payments = MutableStateFlow<List<PaymentModel>>(emptyList())

    override fun getCards(): Flow<List<CardModel>> = _cards

    override fun addCard(card: CardModel) {
        _cards.value = _cards.value + card
    }

    override fun clearCards() {
        _cards.value = emptyList()
    }

    override fun makePayment(payment: PaymentModel) {
        _payments.value = _payments.value + payment
    }

    override fun getPayments(): Flow<List<PaymentModel>> = _payments

    override fun clearPayments() {
        _payments.value = emptyList()
    }

    override fun login(user: String, password: String) = true
}