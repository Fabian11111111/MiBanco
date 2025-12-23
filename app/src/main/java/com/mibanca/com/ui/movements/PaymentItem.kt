package com.mibanca.com.ui.movements

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.mibanca.com.domain.model.PaymentModel

@Composable
fun PaymentItem(payment: PaymentModel) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surface)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                "Pago a ${payment.recipient}",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )

            Text("Motivo: ${payment.reason}", style = MaterialTheme.typography.bodyMedium)
            Text("De: **** ${payment.fromCard.takeLast(4)}", style = MaterialTheme.typography.bodyMedium)
            Text("A: **** ${payment.toCard.takeLast(4)}", style = MaterialTheme.typography.bodyMedium)

            Divider(modifier = Modifier.padding(vertical = 6.dp))

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Fecha: ${payment.date}", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                Text("Hora: ${payment.time}", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
            }
        }
    }
}