# Fitur Dark Mode dan Pengaturan Tema

Menambahkan dukungan Dark Mode yang dapat diatur oleh pengguna (Light, Dark, atau System Default) menggunakan Jetpack DataStore untuk penyimpanan preferensi.

## User Review Required

> [!IMPORTANT]
> Saya akan mengubah beberapa warna hardcoded di `WeatherScreen.kt` agar dapat menyesuaikan dengan tema gelap (menggunakan `MaterialTheme.colorScheme`). Beberapa gradasi biru mungkin akan terlihat sedikit berbeda dalam mode gelap untuk menjaga keterbacaan.

## Proposed Changes

### 1. Dasar-dasar (Dependencies & Persistence)

#### [MODIFY] [libs.versions.toml](file:///D:/Semester 6/Pemrograman Mobile/Dams/6-CuacaApp/gradle/libs.versions.toml)
- Menambahkan library DataStore Preferences.

#### [MODIFY] [build.gradle.kts](file:///D:/Semester 6/Pemrograman Mobile/Dams/6-CuacaApp/app/build.gradle.kts)
- Menerapkan dependensi DataStore.

#### [NEW] [ThemeSettings.kt](file:///D:/Semester 6/Pemrograman Mobile/Dams/6-CuacaApp/app/src/main/java/com/appcuaca/data/local/ThemeSettings.kt)
- Membuat kelas untuk mengelola penyimpanan preferensi tema (Light, Dark, Auto) menggunakan DataStore.

---

### 2. UI & Theme Integration

#### [MODIFY] [Theme.kt](file:///D:/Semester 6/Pemrograman Mobile/Dams/6-CuacaApp/app/src/main/java/com/appcuaca/ui/theme/Theme.kt)
- Memastikan skema warna gelap (`DarkColorScheme`) terdefinisi dengan baik.

#### [MODIFY] [MainActivity.kt](file:///D:/Semester 6/Pemrograman Mobile/Dams/6-CuacaApp/app/src/main/java/com/appcuaca/MainActivity.kt)
- Menghubungkan `ThemeSettings` dengan `AppCuacaTheme` agar aplikasi merespons perubahan tema secara global.

#### [MODIFY] [WeatherViewModel.kt](file:///D:/Semester 6/Pemrograman Mobile/Dams/6-CuacaApp/app/src/main/java/com/appcuaca/ui/viewmodel/WeatherViewModel.kt)
- Menambahkan state untuk preferensi tema saat ini.

---

### 3. Screen Updates

#### [MODIFY] [WeatherScreen.kt](file:///D:/Semester 6/Pemrograman Mobile/Dams/6-CuacaApp/app/src/main/java/com/appcuaca/ui/screen/WeatherScreen.kt)
- Mengganti warna hardcoded (seperti `Color(0xFFF5F5F5)`) dengan `MaterialTheme.colorScheme`.
- Menambahkan ikon "Settings" di header untuk membuka dialog pemilihan tema.
- Membuat `ThemeSelectionDialog` Composable.

## Verification Plan

### Manual Verification
1. Membuka menu pengaturan/settings di pojok kanan atas.
2. Memilih mode "Gelap" (Dark) dan memastikan seluruh UI berubah menjadi gelap.
3. Memilih mode "Terang" (Light) dan memastikan UI kembali terang.
4. Memilih mode "Sistem" (System) dan memastikan UI mengikuti pengaturan sistem Android.
5. Menutup aplikasi dan membukanya kembali untuk memastikan pengaturan tema tersimpan.
