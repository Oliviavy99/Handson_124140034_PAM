
package com.itera.pam.p6.latihan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

// Hands-on 3: Tampilkan Data di Compose dengan Loading/Error UI

@Composable
fun Handson3Screen() {
    // Membuat state holder
    val holder = remember {
        UserListStateHolder()
    }

    // Mengambil state dari StateFlow
    val state by holder.state.collectAsState()

    // Memuat data saat halaman pertama kali dibuka
    LaunchedEffect(Unit) {
        holder.load()
    }

    // Coroutine scope untuk tombol Coba Lagi
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Daftar Pengguna",
            style = MaterialTheme.typography.headlineSmall
        )

        when (val currentState = state) {

            // Kondisi Loading
            is UiState.Loading -> {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    CircularProgressIndicator()
                    Text("Memuat data...")
                }
            }

            // Kondisi Success
            is UiState.Success -> {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(currentState.users) { user ->
                        Card(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp)
                            ) {
                                Text(
                                    text = user.name,
                                    style = MaterialTheme.typography.titleMedium
                                )

                                Text(
                                    text = user.email,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                    }
                }
            }

            // Kondisi Error
            is UiState.Error -> {
                Text(
                    text = "Terjadi kesalahan: ${currentState.message}",
                    color = MaterialTheme.colorScheme.error
                )

                Button(
                    onClick = {
                        scope.launch {
                            holder.load()
                        }
                    }
                ) {
                    Text("Coba Lagi")
                }
            }
        }
    }
}
