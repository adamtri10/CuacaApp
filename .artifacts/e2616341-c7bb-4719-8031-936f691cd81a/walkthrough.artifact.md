# Walkthrough - Fitur Pencarian Kota dan Detail Cuaca

Saya telah berhasil menambahkan fitur pencarian kota dan detail cuaca harian ke aplikasi Anda.

## Perubahan Utama

### 1. Fitur Pencarian Kota (Dynamic Search)
- **SearchBar**: Menambahkan kolom pencarian di bagian atas layar.
- **Geocoding API**: Mengintegrasikan API pencarian lokasi untuk mendapatkan koordinat (latitude/longitude) kota yang dicari.
- **Selection**: Pengguna dapat memilih kota dari hasil pencarian, dan data cuaca akan segera diperbarui sesuai lokasi tersebut.

### 2. Detail Cuaca Harian
- **Interactive Cards**: Kartu cuaca sekarang dapat diklik.
- **Bottom Sheet Detail**: Saat kartu diklik, akan muncul panel bawah yang menampilkan informasi lebih rinci:
    - Suhu Maksimal & Minimal
    - Curah Hujan (mm)
    - Probabilitas Hujan (%)
    - **Baru**: Kecepatan Angin (km/h)
    - **Baru**: Indeks UV (UV Index)

### 3. Pembaruan Data Layer
- Memperbarui `WeatherResponse` dan `DayForecast` untuk mendukung field data baru.
- Menambahkan endpoint pencarian pada `WeatherApiService`.
- Menyesuaikan `WeatherRepository` dan `WeatherViewModel` untuk menangani logika pencarian dan perubahan lokasi.

## Cara Menguji
1. Jalankan aplikasi.
2. Klik ikon pencarian di header dan ketik nama kota (misal: "Jakarta" atau "Bandung").
3. Pilih salah satu hasil yang muncul.
4. Klik salah satu kartu cuaca untuk melihat detail lengkap di bagian bawah.

> [!TIP]
> Fitur pencarian memerlukan koneksi internet aktif untuk mengakses Geocoding API dari Open-Meteo.
