package com.mibanca.com.domain.usecase

import com.mibanca.com.domain.model.PaymentModel
import com.mibanca.com.domain.repository.BancaRepository
import javax.inject.Inject

class MakePaymentUseCase @Inject constructor(
    private val repository: BancaRepository
) {

    operator fun invoke(payment: PaymentModel): Result<Unit> {

        if (payment.fromCard.isBlank())
            return Result.failure(Exception("Selecciona una tarjeta"))

        if (!payment.toCard.matches(Regex("\\d{16}")))
            return Result.failure(Exception("Tarjeta destino inválida"))

        if (payment.recipient.isBlank())
            return Result.failure(Exception("Nombre del destinatario requerido"))

        if (payment.reason.isBlank())
            return Result.failure(Exception("Motivo requerido"))

        repository.makePayment(payment)
        return Result.success(Unit)
    }
}