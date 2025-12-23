package com.mibanca.com.ui.cards

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mibanca.com.domain.model.CardModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CardsModal(
    cards: List<CardModel>,
    onDismiss: () -> Unit,
    onCardSelected: (CardModel) -> Unit
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                Text(
                    text = "Tarjetas guardadas",
                    style = MaterialTheme.typography.titleLarge
                )
            }


            if (cards.isEmpty()) {
                Text("No hay tarjetas registradas")
            } else {
                cards.forEach { card ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        onClick = {
                            onCardSelected(card)
                        }
                    ) {
                        Column(Modifier.padding(12.dp)) {
                            Text(card.holderName, style = MaterialTheme.typography.titleMedium)
                            Text("**** **** **** ${card.number.takeLast(4)}")
                            Text("Vence: ${card.expiry}")
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = onDismiss
            ) {
                Text("Cerrar")
            }
        }
    }
}