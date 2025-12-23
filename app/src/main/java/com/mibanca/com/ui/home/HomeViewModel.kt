package com.mibanca.com.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mibanca.com.domain.usecase.ClearDataUseCase
import com.mibanca.com.domain.usecase.GetCardsUseCase
import com.mibanca.com.domain.usecase.GetPaymentsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    getCardsUseCase: GetCardsUseCase,
    getPaymentsUseCase: GetPaymentsUseCase,
    private val clearDataUseCase: ClearDataUseCase
) : ViewModel() {

    val hasCards = getCardsUseCase()
        .map { cards -> cards?.isNotEmpty() == true }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = false
        )

    val hasMovements = getPaymentsUseCase()
        .map { payments -> payments?.isNotEmpty() == true }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = false
        )

    fun clearAllData() {
        clearDataUseCase()
    }
}