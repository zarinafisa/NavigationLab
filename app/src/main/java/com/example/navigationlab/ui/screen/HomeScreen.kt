package com.example.navigationlab.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.navigationlab.ui.home.HomeUiState

@Composable
fun HomeScreen(
    uiState: HomeUiState,
    searchQuery: String,
    sortAscending: Boolean,
    onSearchQueryChange: (String) -> Unit,
    onToggleSort: () -> Unit,
    onRefresh: () -> Unit,
    onStudentClick: (Int) -> Unit,
    onRetry: () -> Unit,
    onOpenFavorites: () -> Unit,
    onOpenLocation: () -> Unit,
    onOpenProfile: () -> Unit,
    onOpenAbout: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Home", style = MaterialTheme.typography.headlineMedium)
        Text("Daftar Mahasiswa", style = MaterialTheme.typography.titleMedium)

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = onSearchQueryChange,
                label = { Text("Cari profil") },
                singleLine = true,
                modifier = Modifier.weight(1f)
            )
            Button(onClick = onRefresh) { Text("Refresh") }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                if (sortAscending) "Urutan: A-Z" else "Urutan: Z-A",
                modifier = Modifier.weight(1f)
            )
            Switch(checked = sortAscending, onCheckedChange = { onToggleSort() })
        }

        Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
            when {
                uiState.isLoading -> {
                    CircularProgressIndicator(Modifier.align(Alignment.Center))
                }
                uiState.errorMessage != null -> {
                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(uiState.errorMessage)
                        Button(onClick = onRetry) { Text("Coba Lagi") }
                    }
                }
                else -> {
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(uiState.students, key = { it.id }) { student ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onStudentClick(student.id) }
                            ) {
                                Text(
                                    text = "${student.id} - ${student.name}",
                                    modifier = Modifier.padding(16.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        Button(onClick = onOpenFavorites) { Text("Buka Favorit") }
        Button(onClick = onOpenLocation) { Text("Buka Lokasi") }
        OutlinedButton(onClick = onOpenProfile) { Text("Buka Profile") }
        OutlinedButton(onClick = onOpenAbout) { Text("Buka About") }
    }
}