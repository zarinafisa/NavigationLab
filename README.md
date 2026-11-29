# NavigationLab: Modul Praktikum 08

**Asynchronous Programming dengan Kotlin Coroutines & Flow**

Pemrograman Aplikasi Perangkat Bergerak (CIF62041), TIF-D
Fakultas Ilmu Komputer, Universitas Brawijaya, 2026

| | |
|---|---|
| Nama | Nafisa Rafa Zarin |
| NIM | 245150200111050 |

---

## Deskripsi

Project ini melanjutkan **NavigationLab** dari Modul 07. Implementasi REST API yang sebelumnya memakai Retrofit callback (`Call.enqueue`) di-refactor menjadi **suspend function**, coroutine di ViewModel (`viewModelScope`), dan **StateFlow** sebagai state holder. Pencarian dibuat reaktif memakai operator Flow, dan state dikoleksi secara lifecycle-aware di Jetpack Compose.

## Fitur

- Data awal dari `GET /users?limit=10`, detail dari `GET /users/{id}`
- Pencarian reaktif otomatis setelah pengguna berhenti mengetik (debounce 500 ms)
- Query kosong memuat kembali daftar awal
- Tombol **Refresh** (mengulang request sesuai query aktif)
- Loading, success, dan error state dengan tombol **Coba Lagi**
- Navigasi Home → Detail → Back, serta Profile dan About tetap berfungsi

## Perubahan Utama dari Modul 07

| Komponen | Modul 07 | Modul 08 |
|---|---|---|
| `StudentApiService` | `fun ...: Call<T>` | `suspend fun ...: T` |
| Remote data source & repository | callback | `suspend function` |
| ViewModel state | `mutableStateOf` | `MutableStateFlow` → `StateFlow` |
| Menjalankan async | `enqueue` | `viewModelScope.launch` |
| Membaca state di Compose | langsung | `collectAsStateWithLifecycle()` |
| Pencarian | tombol Cari | `debounce` + `distinctUntilChanged` + `collectLatest` |

## Arsitektur

```
Compose UI → ViewModel → Repository → Remote Data Source → REST API
 (collectAsStateWithLifecycle)  (viewModelScope + StateFlow)  (suspend)  (Retrofit suspend)
```

Alur pencarian reaktif:

```
searchQuery (StateFlow) → debounce(500) → distinctUntilChanged → collectLatest → repository → HomeUiState
```

## Struktur Package

```
com.example.navigationlab/
├── data/
│   ├── model/Student.kt
│   ├── remote/
│   │   ├── dto/ (UserDto.kt, UserResponse.kt)
│   │   ├── RetrofitClient.kt
│   │   ├── StudentApiService.kt
│   │   └── StudentRemoteDataSource.kt
│   └── repository/ (StudentRepository.kt, DefaultStudentRepository.kt)
├── navigation/NavigationLabApp.kt
├── ui/
│   ├── detail/ (DetailUiState.kt, DetailViewModel.kt)
│   ├── home/ (HomeUiState.kt, HomeViewModel.kt)
│   └── screen/ (HomeScreen, DetailScreen, ProfileScreen, AboutScreen)
├── Routes.kt
└── MainActivity.kt
```

## Teknologi

- Kotlin, Jetpack Compose (Material 3), Navigation Compose
- Retrofit 3.0.0 (suspend) + Gson
- Kotlin Coroutines, `StateFlow`, Flow operators
- Lifecycle `viewmodel-compose` dan `runtime-compose` 2.11.1

## Cara Menjalankan

1. Buka project di Android Studio, lakukan **Gradle Sync**.
2. Jalankan pada emulator/perangkat yang terhubung internet.

## Pengujian

- [x] Retrofit service tidak lagi mengembalikan `Call<T>`
- [x] Remote data source dan repository memakai suspend function
- [x] ViewModel memakai `viewModelScope.launch`
- [x] `MutableStateFlow` private, UI menerima `StateFlow`
- [x] Home dan Detail memakai `collectAsStateWithLifecycle()`
- [x] Data awal API tampil; error state muncul saat internet mati; retry tanpa crash
- [x] Pencarian berjalan otomatis setelah debounce; query kosong memuat daftar awal
- [x] Klik hasil membuka Detail yang benar; back stack tetap benar

##