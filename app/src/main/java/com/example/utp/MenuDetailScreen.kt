package com.example.utp

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun MenuDetailScreen(item: MenuItem, onUpdateQuantity: (Int) -> Unit, onBack: () -> Unit) {
    var qty by rememberSaveable { mutableIntStateOf(item.quantity) }

    Column(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Product Detail", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(24.dp))

        Text(item.name, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text("Price: Rp ${item.price}", fontSize = 18.sp)

        Spacer(Modifier.height(24.dp))

        Text("Quantity: $qty", fontSize = 20.sp)

        Row(verticalAlignment = Alignment.CenterVertically) {
            Button(onClick = { if (qty > 0) qty-- }) {
                Text("-")
            }

            Spacer(Modifier.width(16.dp))

            Button(onClick = { qty++ }) {
                Text("+")
            }
        }

        Spacer(Modifier.height(32.dp))

        Button(
            onClick = {
                onUpdateQuantity(qty)
                onBack()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Update Order")
        }
    }
    }