# Instruksi Build dan Install Aplikasi

## Persyaratan Sistem

1. **Android Studio** (versi terbaru disarankan)
   - Download dari: https://developer.android.com/studio
   
2. **JDK 8 atau lebih tinggi**
   - Biasanya sudah termasuk dengan Android Studio

3. **Android SDK**
   - Minimum SDK: 21 (Android 5.0 Lollipop)
   - Target SDK: 33 (Android 13)

## Langkah-langkah Build

### Metode 1: Menggunakan Android Studio (Disarankan)

1. **Buka Project**
   - Buka Android Studio
   - Pilih **File > Open**
   - Pilih folder project ini: `TUGAS PBO MOBILE V2`

2. **Sync Gradle**
   - Android Studio akan otomatis sync Gradle
   - Jika ada notifikasi, klik **Sync Now**
   - Tunggu hingga sync selesai (bisa beberapa menit pertama kali)

3. **Build APK**
   - Klik menu **Build > Build Bundle(s) / APK(s) > Build APK(s)**
   - Tunggu proses build selesai
   - APK akan ada di: `app/build/outputs/apk/debug/app-debug.apk`

4. **Install ke Device**
   - **Via USB:**
     - Hubungkan Android device via USB
     - Enable **USB Debugging** di Settings > Developer Options
     - Klik tombol **Run** (ikon play hijau) atau tekan **Shift + F10**
   
   - **Via APK File:**
     - Transfer file `app-debug.apk` ke Android device
     - Di device, buka Settings > Security
     - Enable **Install from Unknown Sources**
     - Buka file manager, cari file APK, dan install

### Metode 2: Menggunakan Command Line

1. **Buka Terminal/Command Prompt**
   - Di Windows: PowerShell atau CMD
   - Di Linux/Mac: Terminal

2. **Navigasi ke Folder Project**
   ```bash
   cd "C:\Users\Ghaida\Documents\Alif Alfarizi\TUGAS PBO MOBILE V2"
   ```

3. **Build APK**
   ```bash
   # Windows
   gradlew.bat assembleDebug
   
   # Linux/Mac
   ./gradlew assembleDebug
   ```

4. **APK Location**
   - File APK akan ada di: `app/build/outputs/apk/debug/app-debug.apk`

## Troubleshooting

### Error: "SDK location not found"
- Buka Android Studio
- File > Settings > Appearance & Behavior > System Settings > Android SDK
- Copy path SDK location
- Buat file `local.properties` di root project
- Tambahkan: `sdk.dir=C:\\Users\\YourName\\AppData\\Local\\Android\\Sdk` (sesuaikan path)

### Error: "Gradle sync failed"
- File > Invalidate Caches / Restart
- Pilih **Invalidate and Restart**
- Tunggu Android Studio restart dan sync ulang

### Error: "Minimum SDK version"
- Pastikan device/emulator menggunakan Android 5.0 (API 21) atau lebih tinggi

### APK tidak bisa diinstall
- Pastikan **Install from Unknown Sources** sudah di-enable
- Pastikan device memiliki storage yang cukup
- Coba uninstall versi lama jika ada

## Testing

1. **Install aplikasi** ke device atau emulator
2. **Buka aplikasi** "Pemesanan Tiket"
3. **Test CRUD:**
   - **CREATE:** Klik tombol + (FAB), isi form, klik Simpan
   - **READ:** Lihat daftar tiket di halaman utama, klik tiket untuk lihat detail
   - **UPDATE:** Di halaman detail, edit data, klik Edit
   - **DELETE:** Di halaman detail, klik Hapus, konfirmasi

## Catatan Penting

- Database SQLite akan dibuat otomatis saat pertama kali aplikasi dijalankan
- Data tersimpan lokal di device
- Untuk production build, gunakan `assembleRelease` dan sign APK

## Struktur File Penting

```
TUGAS PBO MOBILE V2/
├── app/
│   ├── build.gradle              # Konfigurasi app module
│   ├── src/main/
│   │   ├── AndroidManifest.xml   # Konfigurasi aplikasi
│   │   ├── java/...              # Source code Java
│   │   └── res/                  # Resources (layout, strings, dll)
│   └── proguard-rules.pro
├── build.gradle                  # Konfigurasi project level
├── settings.gradle               # Settings project
└── gradle.properties             # Properties Gradle
```

## Support

Jika ada masalah, pastikan:
1. Android Studio sudah terinstall dengan benar
2. Android SDK sudah terinstall
3. JDK sudah terinstall
4. Project structure sudah benar
