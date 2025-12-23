package com.mibanca.com.domain.usecase

import com.mibanca.com.domain.model.CardModel
import com.mibanca.com.domain.repository.BancaRepository
import javax.inject.Inject

class AddCardUseCase @Inject constructor(
    private val repository: BancaRepository
) {

    operator fun invoke(card: CardModel): Result<Unit> {

        if (card.holderName.isBlank())
            return Result.failure(Exception("Nombre requerido"))

        if (!card.number.matches(Regex("\\d{16}")))
            return Result.failure(Exception("La tarjeta debe tener 5 dígitos"))

        if (card.expiry.isBlank())
            return Result.failure(Exception("Selecciona fecha de expiración"))

        repository.addCard(card)
        return Result.success(Unit)
    }
}