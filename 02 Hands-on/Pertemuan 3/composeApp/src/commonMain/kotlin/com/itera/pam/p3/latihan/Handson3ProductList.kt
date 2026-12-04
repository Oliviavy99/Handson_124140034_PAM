
package com.itera.pam.p3.latihan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun Handson3Screen() {
    val products = listOf(
        "Laptop" to "Rp8.000.000",
        "Mouse" to "Rp150.000",
        "Keyboard" to "Rp300.000",
        "Headset" to "Rp250.000"
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Product List",
            style = MaterialTheme.typography.headlineSmall
        )

        products.forEach { product ->
            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = product.first,
                        fontWeight = FontWeight.Bold
                    )

                    Text(text = product.second)
                }
            }
        }
    }
}
