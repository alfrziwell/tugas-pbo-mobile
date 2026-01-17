# Aplikasi Pemesanan Tiket Android

Aplikasi mobile Android untuk pemesanan tiket dengan fitur CRUD lengkap, menggunakan 4 pilar OOP, dan terkoneksi dengan database SQLite.

## Fitur

- ✅ **CREATE** - Tambah tiket baru
- ✅ **READ** - Lihat daftar tiket dan detail tiket
- ✅ **UPDATE** - Edit data tiket
- ✅ **DELETE** - Hapus tiket

## 4 Pilar OOP yang Diterapkan

### 1. **ENCAPSULATION (Enkapsulasi)**
- Semua field menggunakan access modifier `private`
- Menggunakan getter dan setter untuk akses data
- Contoh: Class `Tiket`, `DatabaseHelper`, dan semua Activity

### 2. **INHERITANCE (Pewarisan)**
- `Tiket` extends `Entity` (abstract class)
- `TiketBisnis` extends `Tiket`
- Contoh penggunaan: Constructor `super()`, method overriding

### 3. **POLYMORPHISM (Polimorfisme)**
- Method `getDisplayText()` di-override di subclass
- Method `hitungTotalHarga()` di-override di `TiketBisnis`
- Contoh: Interface yang sama, implementasi berbeda

### 4. **ABSTRACTION (Abstraksi)**
- Abstract class `Entity` dengan abstract method `getDisplayText()`
- Tidak bisa diinstansiasi langsung, harus melalui subclass

## Struktur Project

```
app/
├── src/main/
│   ├── java/com/pemesanantiket/app/
│   │   ├── MainActivity.java          # Activity utama (daftar tiket)
│   │   ├── TambahTiketActivity.java   # Activity untuk CREATE
│   │   ├── DetailTiketActivity.java   # Activity untuk READ/UPDATE/DELETE
│   │   ├── model/
│   │   │   ├── Entity.java            # Abstract class (ABSTRACTION)
│   │   │   ├── Tiket.java             # Class model (INHERITANCE dari Entity)
│   │   │   └── TiketBisnis.java       # Class model (INHERITANCE dari Tiket)
│   │   └── database/
│   │       └── DatabaseHelper.java    # Helper untuk SQLite database
│   └── res/
│       ├── layout/                     # XML layouts
│       └── values/                     # Resources (strings, colors, arrays)
```

## Cara Build dan Install

### Prerequisites
- Android Studio (dengan Android SDK)
- JDK 8 atau lebih tinggi
- Android device atau emulator (min SDK 21)

### Langkah-langkah:

1. **Buka Project di Android Studio**
   - Buka Android Studio
   - Pilih "Open an Existing Project"
   - Pilih folder project ini

2. **Sync Gradle**
   - Android Studio akan otomatis sync Gradle
   - Jika tidak, klik "Sync Now" atau File > Sync Project with Gradle Files

3. **Build APK**
   - Klik Build > Build Bundle(s) / APK(s) > Build APK(s)
   - Atau jalankan: `./gradlew assembleDebug` (Linux/Mac) atau `gradlew.bat assembleDebug` (Windows)

4. **Install ke Device**
   - **Via Android Studio:**
     - Hubungkan device via USB atau buka emulator
     - Klik Run (Shift+F10) atau klik ikon Run
   
   - **Via APK:**
     - APK akan ada di `app/build/outputs/apk/debug/app-debug.apk`
     - Transfer ke Android device
     - Enable "Install from Unknown Sources" di Settings
     - Install APK

## Database

Aplikasi menggunakan SQLite database dengan tabel `tiket` yang memiliki kolom:
- `id` (INTEGER PRIMARY KEY AUTOINCREMENT)
- `nama_pemesan` (TEXT)
- `jenis_tiket` (TEXT)
- `jumlah_tiket` (INTEGER)
- `tanggal_keberangkatan` (TEXT)
- `harga` (REAL)

## Teknologi yang Digunakan

- **Java** - Bahasa pemrograman
- **Android SDK** - Framework Android
- **SQLite** - Database lokal
- **Material Design Components** - UI Components

## Catatan

- Semua komentar dalam bahasa Indonesia
- Aplikasi menggunakan Material Design untuk UI
- Database dibuat otomatis saat pertama kali aplikasi dijalankan
- Data tersimpan lokal di device

## Lisensi

Project ini dibuat untuk keperluan pembelajaran.
