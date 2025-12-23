package com.mibanca.com.ui.pay

sealed class PayUiState {
    object Idle : PayUiState()
    object Loading : PayUiState()
    object Success : PayUiState()
    data class Error(val message: String) : PayUiState()
}