package com.mibanca.com.domain.usecase

import com.mibanca.com.data.repository.PaymentRepository
import com.mibanca.com.domain.model.PaymentModel
import com.mibanca.com.domain.repository.BancaRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetPaymentsUseCase @Inject constructor(
    private val repository: BancaRepository
) {
    operator fun invoke(): Flow<List<PaymentModel>> =
        repository.getPayments()
}

