# Sistem Booking Klinik

## Deskripsi Program
Program ini merupakan aplikasi konsol Java sederhana yang mensimulasikan proses pemesanan (booking) konsultasi di sebuah klinik. Program ini dibuat sebagai studi kasus untuk menerapkan *Strategy Design Pattern* dalam Java.

Tujuan utama program ini adalah menunjukkan bagaimana sebuah Context (`BookingKlinik`) dapat menjalankan berbagai macam strategi perilaku booking tanpa harus mengubah kode internalnya. Jenis strategi konsultasi yang digunakan dapat diganti-ganti secara fleksibel pada saat runtime sesuai input user.

---

## Penerapan Strategy Pattern

Program ini mengikuti struktur Strategy Pattern sebagai berikut:

| Komponen | File | Penjelasan |
|----------|------|-------------|
| **Strategy Interface** | `JenisKonsultasi.java` | Interface yang mendefinisikan method `mulai()` yang wajib dimiliki semua strategi booking |
| **Concrete Strategy** | `KonsultasiTatapMuka.java` / `KonsultasiTelemedicine.java` / `KunjunganRumah.java` | Implementasi konkret dari strategi booking |
| **Context** | `BookingKlinik.java` | Menyimpan referensi ke `JenisKonsultasi` dan mengeksekusi strategi sesuai yang dipilih |
| **Client** | `SistemBookingKlinik.java` | Kelas main, membaca input user, memilih strategi, lalu menjalankan booking |

---

## Struktur Folder Program
```
SistemBookingKlinik/
├── BookingKlinik.java           // Context
├── JenisKonsultasi.java         // Strategy Interface
├── KonsultasiTatapMuka.java     // Concrete Strategy 1
├── KonsultasiTelemedicine.java  // Concrete Strategy 2
├── KunjunganRumah.java          // Concrete Strategy 3
└── SistemBookingKlinik.java     // Main Client
```

---

## Cara Menjalankan Program

### 1. Kompilasi
Masuk ke folder project, lalu jalankan:

```bash
javac *.java
```

### 2. Jalankan Program

```bash
java SistemBookingKlinik
```

---

## Alur Interaksi Program

User akan diminta input:

- Nama pasien
- Nama dokter
- Jenis konsultasi: `TatapMuka`, `Telemedicine`, atau `KunjunganRumah`

Program lalu menampilkan hasil booking sesuai strategi yang dipilih.

---

## Contoh Output

### Telemedicine
```bash
=== Sistem Booking Klinik ===
Masukkan Nama Pasien: Andika Pratama
Masukkan Nama Dokter Pilihan (cth: Dr. Budi): Dr. Siska

Masukkan jenis konsultasi: 'TatapMuka', 'Telemedicine', atau 'KunjunganRumah'
Telemedicine

--- Booking Dikonfirmasi: TELEMEDICINE ---
Pasien: Andika Pratama
Dokter: Dr. Siska
Status: Link video call akan dikirim ke email/WhatsApp pasien.
```

### Kunjungan Rumah
```bash
=== Sistem Booking Klinik ===
Masukkan Nama Pasien: Budi Santoso
Masukkan Nama Dokter Pilihan (cth: Dr. Budi): Dr. Budi

Masukkan jenis konsultasi: 'TatapMuka', 'Telemedicine', atau 'KunjunganRumah'
KunjunganRumah

--- Booking Dikonfirmasi: KUNJUNGAN RUMAH ---
Pasien: Budi Santoso
Dokter: Dr. Budi
Status: Dokter akan segera berangkat ke alamat pasien.
```

