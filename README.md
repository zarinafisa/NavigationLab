# NavigationLab: Modul Praktikum 07

**Mengambil Data Eksternal dengan REST API & Retrofit**

Pemrograman Aplikasi Perangkat Bergerak (CIF62041), TIF-D
Fakultas Ilmu Komputer, Universitas Brawijaya, 2026

| | |
|---|---|
| Nama | Nafisa Rafa Zarin |
| NIM | 245150200111050 |

---

## Deskripsi

Project ini melanjutkan **NavigationLab** dari Modul 06. Sumber data in-memory (`StudentLocalDataSource`) diganti dengan layanan REST API eksternal [DummyJSON](https://dummyjson.com/docs/users) menggunakan **Retrofit** dan **Gson**. Aplikasi mengambil JSON melalui HTTP, memetakannya ke DTO, mengubahnya menjadi model aplikasi, lalu menampilkannya di Jetpack Compose lengkap dengan kondisi *loading*, *success*, dan *error*.

## Fitur

- Menampilkan daftar 10 profil dari endpoint `GET /users?limit=10`
- Detail profil (nama, email, university) dari `GET /users/{id}`
- Loading indicator saat data diminta
- Error state dengan tombol **Coba Lagi** saat koneksi gagal (tanpa crash)
- **Pencarian profil** lewat TextField + tombol **Cari** (`GET /users/search?q=...`)
- Query kosong + tombol Cari memuat ulang daftar awal
- Navigasi Home → Detail → Back, serta Profile dan About tetap berfungsi

## Arsitektur

```
Compose UI → ViewModel → Repository → Remote Data Source → REST API
(HomeScreen)  (HomeViewModel)  (DefaultStudentRepository)  (StudentRemoteDataSource)  (Retrofit + Gson)
```

UI hanya merender state dan mengirim event. ViewModel meminta data lewat repository. Repository memetakan DTO menjadi model `Student`. Detail teknis Retrofit hanya berada di layer `data/remote`, tidak ada di composable.

## Struktur Package

```
com.example.navigationlab/
├── data/
│   ├── model/
│   │   └── Student.kt
│   ├── remote/
│   │   ├── dto/
│   │   │   ├── UserDto.kt
│   │   │   └── UserResponse.kt
│