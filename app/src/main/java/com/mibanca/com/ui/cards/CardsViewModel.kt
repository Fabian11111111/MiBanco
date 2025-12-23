package com.mibanca.com.ui.cards

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mibanca.com.domain.model.CardModel
import com.mibanca.com.domain.usecase.AddCardUseCase
import com.mibanca.com.domain.usecase.GetCardsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class CardsViewModel @Inject constructor(
    getCardsUseCase: GetCardsUseCase,
    private val addCardUseCase: AddCardUseCase
) : ViewModel() {

    val cards = getCardsUseCase()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    fun addCard(card: CardModel): Result<Unit> =
        addCardUseCase(card)
}