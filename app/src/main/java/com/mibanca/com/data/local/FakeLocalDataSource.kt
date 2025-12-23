package com.mibanca.com.data.local

import com.mibanca.com.domain.model.CardModel
import com.mibanca.com.domain.model.PaymentModel

object FakeLocalDataSource {
    val cards = mutableListOf<CardModel>()
    val payments = mutableListOf<PaymentModel>()
}
