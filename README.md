# NavigationLab: Modul Praktikum 09

**Penyimpanan Data Lokal dengan DataStore & Room**

Pemrograman Aplikasi Perangkat Bergerak (CIF62041), TIF-D
Fakultas Ilmu Komputer, Universitas Brawijaya, 2026

| | |
|---|---|
| Nama | Nafisa Rafa Zarin |
| NIM | 245150200111050 |

---

## Deskripsi

Project ini melanjutkan **NavigationLab** dari Modul 08 dengan dua bentuk penyimpanan lokal:

- **Preferences DataStore** untuk preferensi sederhana (query pencarian terakhir dan urutan daftar)
- **Room Database** untuk data terstruktur (daftar mahasiswa favorit)

Arsitektur tetap UI → ViewModel → Repository → Data Source, sehingga detail penyimpanan tidak bocor ke composable.

## Fitur

- Query pencarian terakhir tersimpan dan dipulihkan setelah aplikasi dibuka kembali (DataStore)
- Preferensi **sortAscending** (urutkan A-Z / Z-A) yang bertahan setelah restart (DataStore)
- Tombol **Simpan ke Favorit / Hapus dari Favorit** pada Detail (Room)
- Status favorit berubah reaktif lewat Flow
- **FavoritesScreen** menampilkan daftar favorit (nama dan email), otomatis berubah saat favorit ditambah/dihapus
- Menekan item favorit membuka Detail mahasiswa terkait
- REST API, coroutine, search, retry, dan navigasi dari modul sebelumnya tetap berfungsi

## DataStore vs Room

| | Preferences DataStore | Room |
|---|---|---|
| Cocok untuk | Data kecil key-value (query terakhir, tema, flag) | Data terstruktur, query, daftar |
| Di project ini | `last_search_query`, `sort_ascending` | tabel `favorite_students` |

## Arsitektur

```
Compose UI → ViewModel (StateFlow) → Repository → Preferences DataStore
                                                 → Room (DAO + Database)
```

## Struktur Package

```
com.example.navigationlab/
├── data/
│   ├── local/ (FavoriteStudentEntity, FavoriteStudentDao, AppDatabase)
│   ├── preferences/ (UserPreferencesDataStore, UserPreferencesRepository)
│   ├── model/, remote/
│   └── repository/ (StudentRepository, DefaultStudentRepository, FavoriteRepository)
├── navigation/NavigationLabApp.kt
├── ui/
│   ├── detail/ (DetailUiState, DetailViewModel)
│   ├── favorites/FavoritesViewModel.kt
│   ├── home/ (HomeUiState, HomeViewModel)
│   └── screen/ (Home, Detail, Favorites, Profile, About)
├── Routes.kt
└── MainActivity.kt
```

## Teknologi

- Kotlin, Jetpack Compose, Navigation Compose, Coroutines & Flow
- Retrofit + Gson (DummyJSON)
- Preferences DataStore 1.3.0
- Room 2.8.5 + KSP

## Cara Menjalankan

1. Buka project di Android Studio, lakukan **Gradle Sync** (plugin KSP sudah dipasang).
2. Jalankan pada emulator/perangkat.
3. Cek database di **App Inspection → Database Inspector → navigation_lab.db**, tabel `favorite_students`.

## Pengujian

| No | Skenario | Hasil |
|---|---|---|
| 1 | Buka app setelah query tersimpan | Query terakhir muncul kembali |
| 2 | Simpan mahasiswa sebagai favorit | `isFavorite` menjadi true |
| 3 | Restart aplikasi | Data favorit tetap ada |
| 4 | Hapus dari favorit | Baris Room hilang, status false |
| 5 | Buka Database Inspector | Tabel `favorite_students` terlihat |
| 6 | Internet dimatikan | Data Room tetap ada, request API masuk error state |
| 7 | Navigasi Home → Detail → Back | Back stack tetap benar |

## Tugas Akhir Praktikum

- Route `favorites` dan `FavoritesScreen` (nama dan email) dari Room lewat `FavoritesViewModel` dan `StateFlow`
- Menekan item membuka Detail; menghapus favorit dari Detail otomatis mengubah FavoritesScreen
- Preferensi tambahan `sortAscending` di DataStore, bertahan setelah restart
- Tidak ada akses DAO/DataStore langsung dari composable

## Troubleshooting Singkat

| Gejala | Pemeriksaan |
|---|---|
| `Unresolved reference 'ksp'` | Pasang plugin KSP di 3 file Gradle |
| `Cannot find implementation for AppDatabase` | Cek `ksp(...)` aktif, lalu Rebuild |
| Query tidak kembali | Baca `lastSearchQuery.first()` saat init |
| Favorit tidak berubah di UI | DAO harus mengembalikan Flow dan ViewModel collect |