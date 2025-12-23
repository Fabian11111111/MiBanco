package com.mibanca.com.ui.movements

import androidx.lifecycle.ViewModel
import com.mibanca.com.domain.usecase.GetPaymentsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class MovementsViewModel @Inject constructor(
    private val getPaymentsUseCase: GetPaymentsUseCase
) : ViewModel() {

    val payments = getPaymentsUseCase()
}