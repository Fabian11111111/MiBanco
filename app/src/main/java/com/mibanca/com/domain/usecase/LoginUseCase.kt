package com.mibanca.com.domain.usecase

import com.mibanca.com.domain.repository.BancaRepository
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val repository: BancaRepository
) {

    operator fun invoke(user: String, pass: String): Boolean {
        if (user.length != 6 || pass.length != 6) return false
        return repository.login(user, pass)
    }
}

