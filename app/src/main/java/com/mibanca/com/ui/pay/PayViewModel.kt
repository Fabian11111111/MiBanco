    package com.mibanca.com.ui.pay

    import androidx.lifecycle.ViewModel
    import com.mibanca.com.domain.model.PaymentModel
    import com.mibanca.com.domain.usecase.GetCardsUseCase
    import com.mibanca.com.domain.usecase.MakePaymentUseCase
    import dagger.hilt.android.lifecycle.HiltViewModel
    import kotlinx.coroutines.flow.MutableStateFlow
    import kotlinx.coroutines.flow.asStateFlow
    import javax.inject.Inject

    @HiltViewModel
    class PayViewModel @Inject constructor(
        private val getCardsUseCase: GetCardsUseCase,
        private val makePaymentUseCase: MakePaymentUseCase
    ) : ViewModel() {

        private val _uiState = MutableStateFlow<PayUiState>(PayUiState.Idle)
        val uiState = _uiState.asStateFlow()

        fun getCards() = getCardsUseCase()

        fun pay(
            fromCard: String,
            toCard: String,
            recipient: String,
            reason: String
        ) {
            _uiState.value = PayUiState.Loading

            val result = makePaymentUseCase(
                PaymentModel(
                    fromCard = fromCard,
                    toCard = toCard,
                    recipient = recipient,
                    reason = reason,
                    date = "Hoy",
                    time = "Ahora",
                    location = "CDMX"
                )
            )

            _uiState.value =
                if (result.isSuccess) PayUiState.Success
                else PayUiState.Error("Pago rechazado")
        }
    }