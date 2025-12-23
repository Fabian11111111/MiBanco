package com.mibanca.com.ui.cards

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.mibanca.com.domain.model.CardModel
import java.text.SimpleDateFormat
import java.util.*

private const val CARD_DIGITS = 16

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CardsScreen(
    navController: NavController,
    viewModel: CardsViewModel
) {

    var name by remember { mutableStateOf("") }
    var number by remember { mutableStateOf("") }
    var expiry by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }

    val cards by viewModel.cards.collectAsState(initial = emptyList())

    var showCardsModal by remember { mutableStateOf(false) }
    var showDatePicker by remember { mutableStateOf(false) }

    val focusRequester = remember { FocusRequester() }
    val focusManager = LocalFocusManager.current

    val isCardValid = number.length == CARD_DIGITS
    val isFormValid = name.isNotBlank() && isCardValid && expiry.isNotBlank()

    val datePickerState = rememberDatePickerState()

    if (showDatePicker) {
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    datePickerState.selectedDateMillis?.let {
                        expiry = SimpleDateFormat(
                            "dd/MM/yyyy",
                            Locale.getDefault()
                        ).format(Date(it))
                    }
                    showDatePicker = false
                }) { Text("Aceptar") }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text("Cancelar")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    if (showCardsModal) {
        CardsModal(
            cards = cards,
            onDismiss = { showCardsModal = false },
            onCardSelected = {  }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("MIS TARJETAS")
                    }
                },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Regresar")
                    }
                }
            )
        },
        content = { padding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(24.dp),
                contentAlignment = Alignment.TopCenter
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {

                    Button(
                        modifier = Modifier.fillMaxWidth(),
                        enabled = cards.isNotEmpty(),
                        onClick = { showCardsModal = true }
                    ) {
                        Text("Ver tarjetas guardadas")
                    }

                    Divider()

                    TextField(
                        value = name,
                        onValueChange = {
                            if (it.length <= 100) name = it
                        },
                        label = { Text("Nombre del tarjetahabiente") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .focusRequester(focusRequester),
                        singleLine = true
                    )

                    TextField(
                        value = number,
                        onValueChange = {
                            if (it.length <= CARD_DIGITS && it.all(Char::isDigit)) {
                                number = it
                            }
                        },
                        label = { Text("Número de tarjeta") },
                        modifier = Modifier.fillMaxWidth(),
                        isError = number.isNotEmpty() && !isCardValid,
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                    )

                    Text(
                        text = "${number.length}/$CARD_DIGITS dígitos",
                        color =
                            if (number.isEmpty() || isCardValid)
                                MaterialTheme.colorScheme.onSurfaceVariant
                            else
                                MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )

                    TextField(
                        value = expiry,
                        onValueChange = {},
                        label = { Text("Fecha de expiración (dd/MM/yyyy)") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { showDatePicker = true },
                        enabled = false,
                        singleLine = true
                    )

                    error?.let {
                        Text(it, color = MaterialTheme.colorScheme.error)
                    }

                    Button(
                        enabled = isFormValid,
                        modifier = Modifier.fillMaxWidth(),
                        onClick = {
                            val result = viewModel.addCard(
                                CardModel(name, number, expiry)
                            )

                            if (result.isSuccess) {
                                name = ""
                                number = ""
                                expiry = ""
                                error = null

                                focusManager.clearFocus()
                                focusRequester.requestFocus()
                            } else {
                                error = result.exceptionOrNull()?.message
                            }
                        }
                    ) {
                        Text("Agregar tarjeta")
                    }
                }
            }
        }
    )
}