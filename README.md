# Sistem Absensi dan Gaji Pegawai

Aplikasi Java sederhana berbasis CLI untuk mengelola absensi dan perhitungan gaji pegawai.

## Fitur

1. **Manajemen Pegawai**
   - Tambah pegawai baru
   - Lihat daftar pegawai

2. **Manajemen Absensi**
   - Input absensi harian (Hadir, Izin, Sakit, Alfa)
   - Lihat riwayat absensi

3. **Perhitungan Gaji**
   - Hitung gaji berdasarkan jumlah kehadiran
   - Laporan gaji semua pegawai

## Cara Menjalankan

### Compile
```bash
javac SistemAbsensiGaji.java Pegawai.java Absensi.java
```

### Run
```bash
java SistemAbsensiGaji
```

## Struktur Project

```
Tugas_Javadocs/
├── Pegawai.java              # Class entity Pegawai
├── Absensi.java              # Class entity Absensi
├── SistemAbsensiGaji.java    # Main class dengan CLI
├── README.md                 # Dokumentasi project
└── docs/                     # Dokumentasi JavaDocs (HTML)
    └── index.html            # Buka untuk melihat dokumentasi
```

## Dokumentasi JavaDocs

### Generate Dokumentasi
```bash
# Windows
& "C:\Program Files\Java\jdk-22\bin\javadoc.exe" -d docs -encoding UTF-8 -charset UTF-8 -author -version Pegawai.java Absensi.java SistemAbsensiGaji.java

# Linux/Mac
javadoc -d docs -encoding UTF-8 -charset UTF-8 -author -version Pegawai.java Absensi.java SistemAbsensiGaji.java
```

### Akses Dokumentasi
```bash
start docs\index.html
```

## Data Dummy

Aplikasi sudah dilengkapi dengan data dummy untuk testing:
- 3 pegawai (1 Manager, 2 Staff)
- Beberapa data absensi

## Catatan

- Gaji dihitung berdasarkan jumlah hari dengan status "Hadir"
- Format tanggal: YYYY-MM-DD (contoh: 2025-11-10)
- Menggunakan Java native tanpa library eksternal

---

**Author:** System | **Version:** 1.0 | **Date:** November 10, 2025
