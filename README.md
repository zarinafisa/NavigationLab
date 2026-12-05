# NavigationLab: Modul Praktikum 10

**Location Services dan Permission**

Pemrograman Aplikasi Perangkat Bergerak (CIF62041), TIF-D
Fakultas Ilmu Komputer, Universitas Brawijaya, 2026

| | |
|---|---|
| Nama | Nafisa Rafa Zarin |
| NIM | 245150200111050 |

---

## Deskripsi

Project ini melanjutkan **NavigationLab** dari Modul 09 dengan fitur lokasi perangkat. Aplikasi meminta izin lokasi saat runtime (Activity Result API), lalu mengambil **satu lokasi terkini** memakai `FusedLocationProviderClient`. Hanya foreground location yang dipakai, tanpa background location dan tanpa continuous tracking.

## Fitur

- Tombol **Ambil Lokasi Saya** dengan dialog runtime permission (COARSE + FINE)
- Label jenis akses: **Precise** atau **Approximate**
- Menampilkan latitude, longitude, accuracy (meter), dan waktu terakhir diperbarui
- Tombol **Perbarui Lokasi** (tanpa dialog izin jika izin masih ada)
- Pesan izin ditolak, tombol **Minta Izin Lagi**, dan tombol **Buka Pengaturan**
- Loading, success, permission denied, dan error state lewat `StateFlow`
- REST API, Room, DataStore, dan navigasi dari modul sebelumnya tetap berfungsi

## Arsitektur

```
LocationScreen (permission dialog) → LocationViewModel (StateFlow) → LocationRepository → FusedLocationProviderClient
```

## Struktur Package

```
com.example.navigationlab/
├── data/
│   ├── location/ (DeviceLocation, LocationRepository, DefaultLocationRepository)
│   ├── local/, preferences/, model/, remote/, repository/
├── navigation/NavigationLabApp.kt
├── ui/
│   ├── location/ (LocationUiState, LocationViewModel)
│   ├── detail/, favorites/, home/
│   └── screen/ (Home, Detail, Favorites, Location, Profile, About)
├── Routes.kt
└── MainActivity.kt
```

## Teknologi

- Kotlin, Jetpack Compose, Navigation Compose, Coroutines & Flow
- Google Play services Location 21.4.0
- kotlinx-coroutines-play-services 1.11.0
- Room, DataStore, Retrofit dari modul sebelumnya

## Cara Menjalankan

1. Buka project di Android Studio, lakukan **Gradle Sync**.
2. Gunakan emulator **Google APIs / Google Play** atau perangkat fisik.
3. Emulator: **Extended Controls → Location** untuk mengirim titik lokasi uji.

## Pengujian

| No | Skenario | Hasil |
|---|---|---|
| 1 | Izin Precise lalu Ambil Lokasi Saya | Latitude, longitude, accuracy tampil, label Precise |
| 2 | Izin Approximate | Aplikasi tetap bekerja, label Approximate |
| 3 | Izin ditolak | Tidak crash, pesan dan tombol Minta Izin Lagi muncul |
| 4 | Perbarui Lokasi saat izin ada | Lokasi diminta ulang tanpa dialog |
| 5 | Location dimatikan | State error, tidak crash |
| 6 | Regression REST API, favorit, pencarian | Tetap berfungsi |

## Tugas Praktikum

- Label **Precise / Approximate**
- Accuracy dalam meter dan waktu terakhir diperbarui
- Tombol **Perbarui Lokasi**
- Pesan izin ditolak dan tombol **Minta Izin Lagi**
- Stabil saat lokasi tidak tersedia atau hanya approximate

## Troubleshooting Singkat

| Gejala | Pemeriksaan |
|---|---|
| `SecurityException` | Cek COARSE/FINE sebelum `getCurrentLocation()` |
| `Unresolved reference 'await'` | Dependency `coroutines-play-services` dan import `kotlinx.coroutines.tasks.await` |
| Dialog izin tidak muncul | Izin sudah diberikan atau ditolak permanen, cek App info → Permissions |
| Lokasi null | Aktifkan Location, kirim koordinat dari Extended Controls |