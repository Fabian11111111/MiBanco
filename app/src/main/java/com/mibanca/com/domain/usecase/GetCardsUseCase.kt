package com.mibanca.com.domain.usecase

import com.mibanca.com.domain.model.CardModel
import com.mibanca.com.domain.repository.BancaRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCardsUseCase @Inject constructor(
    private val repository: BancaRepository
) {
    operator fun invoke(): Flow<List<CardModel>> =
        repository.getCards()
}
