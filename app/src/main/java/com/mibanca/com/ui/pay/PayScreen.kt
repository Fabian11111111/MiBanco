package com.mibanca.com.ui.pay

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.mibanca.com.ui.cards.CardsModal

private const val CARD_DIGITS = 16

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PayScreen(
    navController: NavController,
    viewModel: PayViewModel
) {
    val cards by viewModel.getCards().collectAsState(initial = emptyList())
    val uiState by viewModel.uiState.collectAsState()

    var selectedCard by remember { mutableStateOf<String?>(null) }
    var toCard by remember { mutableStateOf("") }
    var recipient by remember { mutableStateOf("") }
    var reason by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    var showCardsModal by remember { mutableStateOf(false) }

    val isFormValid =
        selectedCard != null &&
                toCard.length == CARD_DIGITS &&
                recipient.isNotBlank() &&
                reason.isNotBlank() &&
                uiState !is PayUiState.Loading

    LaunchedEffect(uiState) {
        when (uiState) {
            is PayUiState.Success -> {
                selectedCard = null
                toCard = ""
                recipient = ""
                reason = ""
                error = null
            }
            is PayUiState.Error -> {
                error = (uiState as PayUiState.Error).message
            }
            else -> Unit
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("PAGAR") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = "Atrás"
                        )
                    }
                }
            )
        },
        content = { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Button(
                    modifier = Modifier.fillMaxWidth(),
                    enabled = cards.isNotEmpty(),
                    onClick = { showCardsModal = true }
                ) {
                    Text(
                        selectedCard?.let { "Tarjeta: **** ${it.takeLast(4)}" } ?: "Seleccionar tarjeta"
                    )
                }

                TextField(
                    value = toCard,
                    onValueChange = { input ->
                        toCard = input.filter { it.isDigit() }.take(CARD_DIGITS)
                    },
                    label = { Text("Tarjeta destinatario") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )

                Text(
                    "${toCard.length}/$CARD_DIGITS dígitos",
                    style = MaterialTheme.typography.bodySmall,
                    color =
                        if (toCard.isEmpty() || toCard.length == CARD_DIGITS)
                            MaterialTheme.colorScheme.onSurfaceVariant
                        else
                            MaterialTheme.colorScheme.error
                )

                TextField(
                    value = recipient,
                    onValueChange = {
                        if (it.length <= 100) recipient = it
                    },

                    label = { Text("Nombre destinatario") },
                    singleLine = true
                )

                TextField(
                    value = reason,
                    onValueChange = { reason = it },
                    label = { Text("Motivo de pago") },
                    singleLine = true
                )

                error?.let {
                    Text(it, color = MaterialTheme.colorScheme.error)
                }

                Button(
                    modifier = Modifier.fillMaxWidth(),
                    enabled = isFormValid,
                    onClick = {
                        viewModel.pay(
                            fromCard = selectedCard!!,
                            toCard = toCard,
                            recipient = recipient,
                            reason = reason
                        )
                    }
                ) {
                    if (uiState is PayUiState.Loading)
                        CircularProgressIndicator(
                            modifier = Modifier.size(20.dp),
                            strokeWidth = 2.dp
                        )
                    else
                        Text("Pagar")
                }
            }

            if (showCardsModal) {
                CardsModal(
                    cards = cards,
                    onDismiss = { showCardsModal = false },
                    onCardSelected = {
                        selectedCard = it.number
                        showCardsModal = false
                    }
                )
            }
        }
    )
}