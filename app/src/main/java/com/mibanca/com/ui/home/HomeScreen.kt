package com.mibanca.com.ui.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.mibanca.com.R

@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: HomeViewModel
) {

    val hasCards by viewModel.hasCards.collectAsState()
    val hasMovements by viewModel.hasMovements.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.icon_mit),
                contentDescription = "Logo",
                modifier = Modifier
                    .size(120.dp)
                    .padding(bottom = 16.dp)
            )

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = { navController.navigate("cards") }
            ) {
                Text("Mis tarjetas")
            }

            Button(
                modifier = Modifier.fillMaxWidth(),
                enabled = hasCards,
                onClick = { navController.navigate("pay") }
            ) {
                Text("Pagar")
            }

            Button(
                modifier = Modifier.fillMaxWidth(),
                enabled = hasMovements,
                onClick = { navController.navigate("movements") }
            ) {
                Text("Mis movimientos")
            }

            Divider(modifier = Modifier.padding(vertical = 8.dp))

            OutlinedButton(
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    viewModel.clearAllData()
                    navController.navigate("login") {
                        popUpTo("home") { inclusive = true }
                    }
                }
            ) {
                Text("Cerrar sesión")
            }
        }
    }
}