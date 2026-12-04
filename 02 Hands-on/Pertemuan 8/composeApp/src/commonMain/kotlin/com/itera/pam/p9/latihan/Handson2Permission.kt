
package com.itera.pam.p9.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p9.hasCameraPermission

@Composable
fun Handson2Screen() {
    val izinKamera = hasCameraPermission()

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 2: Permission Check")

        if (izinKamera) {
            Text("Status izin kamera: DIBERIKAN")
            Text("Aplikasi dapat mengakses kamera.")
        } else {
            Text("Status izin kamera: BELUM DIBERIKAN")
            Text("Silakan berikan izin kamera melalui Pengaturan.")
        }

        Button(onClick = {
            // Simulasi tombol minta izin, di luar cakupan hands-on ini
        }) {
            Text("Simulasikan Minta Izin")
        }
    }
}
