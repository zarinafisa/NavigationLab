# NavigationLab

Praktikum 05 Pemrograman Aplikasi Perangkat Bergerak: **Navigation Compose**

Aplikasi Android sederhana untuk mempelajari navigasi antarhalaman pada Jetpack Compose menggunakan `NavHost`, `NavController`, route, argument, dan back stack.

## Identitas

| | |
|---|---|
| Nama | Nafisa Rafa Zarin |
| NIM | 245150200111050 |
| Kelas | TIF - D |
| Mata Kuliah | Pemrograman Aplikasi Perangkat Bergerak (CIF62041) |
| Asisten | Nova Kurnia Putri, Mutiara Shabrina |
| Program Studi | Teknik Informatika, Fakultas Ilmu Komputer, Universitas Brawijaya |

## Tujuan

Memahami cara membangun aplikasi multi-screen berbasis Jetpack Compose menggunakan Navigation Compose, mulai dari membuat route, berpindah antar-screen, mengirim argument sederhana, hingga mengelola back stack.

## Fitur

- **Home** sebagai `startDestination`
- **Detail** menerima argument `studentId` bertipe `Int`
- **Profile** menampilkan informasi sederhana
- **About** dapat dibuka dari Home
- Tombol **Kembali** pada setiap screen memakai `navController.popBackStack()`
- Seluruh screen berada dalam satu `MainActivity` (tidak ada Activity tambahan)

## Alur Navigasi

```
Home ──► Detail (argument: studentId)
  │
  ├────► Profile
  │
  └────► About
```

| Route | Destination | Keterangan |
|---|---|---|
| `home` | HomeScreen | Halaman awal |
| `detail/{studentId}` | DetailScreen | Menerima `studentId` (Int) |
| `profile` | ProfileScreen | Halaman profil |
| `about` | AboutScreen | Halaman tentang aplikasi |

## Struktur Project

```
com.example.navigationlab
├── MainActivity.kt
├── NavigationLabApp.kt      # NavController dan NavHost
├── Routes.kt                # Daftar route
└── ui
    ├── screen
    │   ├── HomeScreen.kt
    │   ├── DetailScreen.kt
    │   ├── ProfileScreen.kt
    │   └── AboutScreen.kt
    └── theme
```

## Teknologi

- Kotlin
- Jetpack Compose (Material 3)
- Navigation Compose `androidx.navigation:navigation-compose:2.9.8`
- Minimum SDK: API 24 (Android 7.0)

## Cara Menjalankan

1. Clone repository ini:
   ```bash
   git clone https://github.com/zarinafisa/NavigationLab.git
   ```
2. Buka folder project di **Android Studio**.
3. Tunggu proses **Gradle Sync** selesai.
4. Jalankan aplikasi pada emulator atau perangkat Android (**Run ▶**).

## Konsep yang Dipelajari

- **Destination**: composable yang dapat dituju (Home, Detail, Profile, About).
- **Route**: identifier tujuan navigasi berupa String.
- **NavController**: koordinator navigasi (`navigate()`, `popBackStack()`) dan pengelola back stack.
- **NavHost**: container yang menampilkan destination aktif dan mendefinisikan navigation graph.
- **Argument**: data sederhana (`studentId`) yang dikirim lewat route `detail/{studentId}` dan dibaca dari `NavBackStackEntry`.
- **Back stack**: tumpukan destination yang menyimpan riwayat navigasi pengguna.

## Screenshot

| Home | Detail | Profile | About |
|---|---|---|---|
| (tambahkan gambar) | (tambahkan gambar) | (tambahkan gambar) | (tambahkan gambar) |

## Catatan

Project ini dibuat untuk keperluan praktikum. Route menggunakan String dan `navArgument` agar konsep route, argument, dan back stack mudah dipahami sebelum beralih ke type-safe routes.
