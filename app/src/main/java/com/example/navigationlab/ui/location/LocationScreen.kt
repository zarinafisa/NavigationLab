package com.example.navigationlab.ui.screen

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.navigationlab.ui.location.LocationUiState
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private fun hasLocationPermission(context: Context): Boolean =
    ContextCompat.checkSelfPermission(
        context, Manifest.permission.ACCESS_COARSE_LOCATION
    ) == PackageManager.PERMISSION_GRANTED ||
            ContextCompat.checkSelfPermission(
                context, Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED

private fun formatTime(millis: Long): String =
    SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(Date(millis))

@Composable
fun LocationScreen(
    uiState: LocationUiState,
    onRefresh: () -> Unit,
    onPermissionDenied: () -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current

    val permissions = arrayOf(
        Manifest.permission.ACCESS_COARSE_LOCATION,
        Manifest.permission.ACCESS_FINE_LOCATION
    )

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { result ->
        val coarse = result[Manifest.permission.ACCESS_COARSE_LOCATION] == true
        val fine = result[Manifest.permission.ACCESS_FINE_LOCATION] == true
        if (coarse || fine) onRefresh() else onPermissionDenied()
    }

    fun requestLocation() {
        if (hasLocationPermission(context)) {
            onRefresh()
        } else {
            permissionLauncher.launch(permissions)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Lokasi", style = MaterialTheme.typography.headlineMedium)

        if (uiState !is LocationUiState.PermissionDenied) {
            Button(onClick = { requestLocation() }) {
                Text(
                    if (uiState is LocationUiState.Idle) "Ambil Lokasi Saya"
                    else "Perbarui Lokasi"
                )
            }
        }

        when (uiState) {
            LocationUiState.Idle -> Text("Lokasi belum diminta")

            LocationUiState.Loading -> CircularProgressIndicator()

            is LocationUiState.Success -> {
                val loc = uiState.location
                Text("Jenis akses: ${if (loc.isPrecise) "Precise" else "Approximate"}")
                Text("Latitude: ${loc.latitude}")
                Text("Longitude: ${loc.longitude}")
                Text(
                    "Accuracy: " +
                            (loc.accuracy?.let { "%.1f m".format(it) } ?: "tidak tersedia")
                )
                Text("Terakhir diperbarui: ${formatTime(loc.updatedAtMillis)}")
            }

            LocationUiState.PermissionDenied -> {
                Text("Izin lokasi ditolak. Aplikasi membutuhkan izin lokasi untuk membaca posisi kamu.")
                Button(onClick = { requestLocation() }) { Text("Minta Izin Lagi") }
                OutlinedButton(onClick = {
                    val intent = Intent(
                        Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                        Uri.fromParts("package", context.packageName, null)
                    )
                    context.startActivity(intent)
                }) { Text("Buka Pengaturan") }
            }

            is LocationUiState.Error -> Text(uiState.message)
        }

        Spacer(Modifier.weight(1f))
        Button(onClick = onBack) { Text("Kembali") }
    }
}