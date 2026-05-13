package com.example.utp

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun MenuListScreen(menuList: List<MenuItem>, onItemClick: (MenuItem) -> Unit) {
    val totalItems = menuList.sumOf { it.quantity }
    val totalPrice = menuList.sumOf { it.quantity * it.price }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Food Menu", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(modifier = Modifier.weight(1f)) {
            items(menuList) { item ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clickable { onItemClick(item) }
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(item.name, fontWeight = FontWeight.Bold)
                            Text("Rp ${item.price}")
                        }
                        Text("Qty: ${item.quantity}")
                    }
                }
            }
        }

        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

        if (totalItems > 0) {
            Column(modifier = Modifier.padding(bottom = 16.dp)) {
                Text("Order Summary", fontWeight = FontWeight.Bold)
                Text("Total Items: $totalItems")
                Text("Total Price: Rp $totalPrice")
            }
        } else {
            Text(
                "No orders yet",
                modifier = Modifier.padding(bottom = 16.dp),
                color = Color.Gray
            )
        }
    }
}