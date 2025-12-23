package com.mibanca.com.domain.usecase

import com.mibanca.com.domain.repository.BancaRepository
import javax.inject.Inject

class ClearDataUseCase @Inject constructor(
    private val repository: BancaRepository
) {
    operator fun invoke() {
        repository.clearCards()
        repository.clearPayments()
    }
}
