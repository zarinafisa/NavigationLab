package com.example.navigationlab.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.navigationlab.ui.detail.DetailUiState

@Composable
fun DetailScreen(
    uiState: DetailUiState,
    onToggleFavorite: () -> Unit,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Detail Student", style = MaterialTheme.typography.headlineMedium)

        when {
            uiState.isLoading -> CircularProgressIndicator()
            uiState.errorMessage != null -> Text(uiState.errorMessage)
            uiState.student != null -> {
                val data = uiState.student
                Text(data.name, style = MaterialTheme.typography.headlineSmall)
                Text("Email: ${data.email}")
                Text("University: ${data.university}")

                Button(onClick = onToggleFavorite) {
                    Text(
                        if (uiState.isFavorite) "Hapus dari Favorit"
                        else "Simpan ke Favorit"
                    )
                }
            }
        }

        Button(onClick = onBack) { Text("Kembali") }
    }
}