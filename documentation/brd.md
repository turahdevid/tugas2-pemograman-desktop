# Dokumen Persyaratan Bisnis (BRD) & Penjelasan Program
## Aplikasi Kasir Restoran Citra Rasa (Tugas Praktik 2)

Dokumen ini disusun untuk menjelaskan spesifikasi bisnis, arsitektur kode, logika perhitungan biaya, kesesuaian kriteria tugas akademik, serta skenario pengujian komprehensif dari aplikasi kasir Restoran Citra Rasa yang dibangun menggunakan bahasa pemrograman Java.

---

## 1. PENJELASAN PROGRAM

Aplikasi **Restoran Citra Rasa** adalah sebuah program kasir berbasis Command Line Interface (CLI) yang dirancang khusus untuk mengelola operasional pesanan pelanggan serta manajemen inventaris menu bagi pemilik restoran. 

Program ini memiliki tingkat kestabilan tinggi karena dilengkapi dengan metode **penanganan kesalahan input (input exception handling)** yang mencegah aplikasi keluar secara tidak sengaja (crash) akibat salah memasukkan jenis data (misalnya menginput huruf ketika program meminta angka).

---

## 2. BUSINESS REQUIREMENT DOCUMENT (BRD)

Dokumen persyaratan bisnis ini mendefinisikan seluruh fungsi sistem yang harus ada guna mendukung operasional Restoran Citra Rasa:

| ID Kebutuhan | Deskripsi Fitur | Pengguna | Logika Sistem / Alur Kerja |
| :--- | :--- | :--- | :--- |
| **BRD-001** | Inisialisasi Data Menu | Sistem | Restoran memiliki minimal 4 menu Makanan dan 4 menu Minuman awal beserta harganya yang ter-inisialisasi otomatis saat aplikasi berjalan. |
| **BRD-002** | Pengelompokan Kategori Menu | Pelanggan / Pemilik | Menu disajikan terpisah antara kategori **Makanan** dan **Minuman** dengan format tabular yang rapi. |
| **BRD-003** | Pemesanan Tanpa Batas | Pelanggan | Pelanggan dapat memesan menu apa saja dengan jumlah yang diinginkan secara berulang sampai mengetikkan kata kunci `'selesai'`. |
| **BRD-004** | Validasi Menu | Pelanggan | Jika pelanggan memasukkan menu yang tidak ada pada daftar (atau nomor indeks di luar batas), sistem akan menampilkan pesan error dan terus meminta input ulang. |
| **BRD-005** | Perhitungan Diskon 10% | Sistem | Jika total belanja bersih makanan/minuman setelah promo kelipatan minuman melebihi **Rp 100.000,-**, pelanggan mendapatkan potongan diskon sebesar 10% dari total tersebut. |
| **BRD-006** | Promo Beli 1 Gratis 1 | Sistem | Jika total belanja kotor melebihi **Rp 50.000,-**, setiap pemesanan minuman dalam kuantitas genap/kelipatan 2 otomatis mendapatkan promo Beli 1 Gratis 1 (gratis 1 untuk setiap kelipatan 2 porsi minuman). |
| **BRD-007** | Pajak & Biaya Pelayanan | Sistem | Biaya keseluruhan akan ditambahkan pajak pertambahan nilai (**PPN 10%**) dari harga setelah diskon, serta biaya pelayanan tetap sebesar **Rp 20.000,-**. |
| **BRD-008** | Cetak Struk Detail | Pelanggan | Mencetak rincian pesanan (nama, jumlah, harga satuan, subtotal item), kalkulasi potongan promo minuman, potongan diskon belanja, biaya pajak, biaya pelayanan, dan total akhir pembayaran secara presisi. |
| **BRD-009** | Manajemen Tambah Menu | Pemilik | Pemilik dapat menambahkan menu makanan/minuman baru secara dinamis sekaligus (menggunakan perulangan). Ukuran array menu akan menyesuaikan secara dinamis. |
| **BRD-010** | Manajemen Ubah Harga | Pemilik | Pemilik dapat mengubah harga menu dengan memilih nomor urut menu, memasukkan nominal baru, dan melakukan konfirmasi `'Ya'` sebelum data terupdate. |
| **BRD-011** | Manajemen Hapus Menu | Pemilik | Pemilik dapat menghapus menu dari sistem. Setelah konfirmasi `'Ya'`, menu dihapus dan urutan indeks array menu teratur kembali secara dinamis. |

---

## 3. FUNGSI DARI SETIAP FILE KODE

Program kasir restoran ini mengadopsi prinsip Pemrograman Berorientasi Objek (OOP) secara murni. Kode program dibagi ke dalam 3 file terpisah dengan tanggung jawab masing-masing:

### A. [Menu.java](file:///c:/Users/DELL/Music/tugas/web%20desktop/Menu.java)
*   **Fungsi**: Kelas model (blueprint) untuk merepresentasikan objek menu makanan atau minuman.
*   **Komponen**:
    *   Atribut `nama` (String), `harga` (double), dan `kategori` (String).
    *   Metode *Constructor* untuk inisialisasi objek Menu baru di memori.
    *   Metode *Getter* dan *Setter* (Enkapsulasi) untuk mengakses dan memperbarui atribut secara aman.

### B. [ItemPesanan.java](file:///c:/Users/DELL/Music/tugas/web%20desktop/ItemPesanan.java)
*   **Fungsi**: Kelas pembantu untuk mewakili satu item menu yang dipesan oleh pelanggan. Kelas ini menggabungkan referensi objek `Menu` dengan kuantitas (`jumlah`) pesanannya.
*   **Komponen**:
    *   Atribut `menu` (Menu) dan `jumlah` (int).
    *   Metode `getSubtotalKotor()` untuk mengalikan harga menu dengan jumlah porsi yang dipesan secara otomatis.

### C. [Main.java](file:///c:/Users/DELL/Music/tugas/web%20desktop/Main.java)
*   **Fungsi**: Kelas kontroler utama program yang menggerakkan seluruh alur kerja aplikasi (CLI, logika keputusan, perulangan, input scanner, dan manajemen database internal berbasis Array).
*   **Metode Utama**:
    *   `main(...)`: Loop menu utama aplikasi (Pelanggan, Pemilik Restoran, Keluar).
    *   `tampilkanDaftarMenu()`: Menampilkan menu terformat berkelompok.
    *   `prosesPemesanan(...)`: Mengontrol antarmuka pengambilan pesanan.
    *   `hitungDanCetakStruk(...)`: Otak penghitungan keuangan (subtotal, promo, diskon, pajak, pelayanan) dan pencetakan struk pembayaran.
    *   `kelolaMenu(...)`: Antarmuka manajemen bagi pemilik restoran.
    *   `tambahMenuToArray(...)` / `hapusMenuFromArray(...)`: Fungsi manipulasi memory array Java secara murni.
    *   `readInt(...)` / `readDouble(...)`: Fungsi pembantu untuk memvalidasi input masukan terminal secara kokoh sehingga program terhindar dari *Runtime Crash*.

---

## 4. LOGIKA PROGRAM & PERHITUNGAN KEUANGAN

Logika perhitungan biaya di Restoran Citra Rasa diproses secara terstruktur berurutan (sequential logic) di dalam metode `hitungDanCetakStruk` sebagai berikut:

```
[Mulai Perhitungan]
       │
       ▼
1. Hitung Subtotal Kotor (Jumlah * Harga Menu dari semua pesanan)
       │
       ▼
2. Apakah Subtotal > Rp 50.000?
       ├── YA ──► Aktifkan Promo "Beli 1 Gratis 1 Minuman"
       │          Untuk setiap item berkategori "Minuman":
       │          - Jumlah Gratis = Jumlah / 2 (pembagian bulat)
       │          - Potongan Promo Minuman = Jumlah Gratis * Harga Minuman Satuan
       │          - Total Promo Minuman = Jumlah seluruh potongan minuman
       └── TIDAK ─► Total Promo Minuman = 0
       │
       ▼
3. Hitung Subtotal Setelah Promo = Subtotal Kotor - Total Promo Minuman
       │
       ▼
4. Apakah Subtotal Setelah Promo > Rp 100.000?
       ├── YA ──► Diskon Belanja 10% = 0.10 * Subtotal Setelah Promo
       └── TIDAK ─► Diskon Belanja 10% = 0
       │
       ▼
5. Hitung Total Bersih Sebelum Pajak & Pelayanan = Subtotal Setelah Promo - Diskon Belanja 10%
       │
       ▼
6. Hitung Pajak PPN 10% = 0.10 * Total Bersih Sebelum Pajak
       │
       ▼
7. Biaya Pelayanan Tetap = Rp 20.000,-
       │
       ▼
8. TOTAL AKHIR PEMBAYARAN = Total Bersih Sebelum Pajak + Pajak PPN 10% + Biaya Pelayanan
       │
       ▼
[Cetak Struk Pembayaran]
```

---

## 5. PETA KESESUAIAN INDIKATOR TUGAS PRAKTIK 2

Seluruh kriteria penilaian dari Tugas Praktik 2 telah diimplementasikan dengan penandaan komentar yang jelas langsung di dalam baris kode program Java:

1.  **Indikator Variabel, Tipe Data, Identifier, dan Keyword pada Class, Object, dan Method**
    *   *Letak Kode*: Tersebar di `Menu.java`, `ItemPesanan.java`, dan `Main.java`.
    *   *Kesesuaian*: Menggunakan variabel primitif (`double`, `int`), tipe referensi (`String`, objek array), access modifier `private`/`public` (Keyword), penamaan variabel deskriptif (Identifier), serta keyword orientasi objek seperti `class`, `this`, dan `new`.
2.  **Indikator Array dan/atau String dalam Method**
    *   *Letak Kode*: `Main.java` pada metode `tambahMenuToArray`, `hapusMenuFromArray`, `tambahItemPesanan`, dan `cariMenu`.
    *   *Kesesuaian*: Array murni digunakan sebagai database state utama (`daftarMenu` dan `daftarPesanan`). Manipulasi penambahan/penghapusan data dilakukan dengan membuat array baru dan melakukan iterasi penyalinan secara dinamis. Metode String seperti `equalsIgnoreCase()` dan `trim()` digunakan untuk pemrosesan teks.
3.  **Indikator Struktur Keputusan (If, If-Else, If-Else If, Switch Case, Nested If)**
    *   *Letak Kode*: `Main.java` pada pemilihan menu utama (`switch`), logika kelayakan diskon dan pajak (`if-else`), validasi konfirmasi Ya/Tidak (`if-else if`), serta perhitungan kelipatan promo minuman (`nested-if` di dalam loop).
4.  **Indikator Struktur Pengulangan (For, For-Each, While, Do-While)**
    *   *Letak Kode*: `Main.java` pada alur pemesanan tidak terbatas (`while(true)`), perulangan tambah menu berulang kali sekaligus (`while` dinamis), penyalinan array (`for` biasa), serta pencetakan dan kalkulasi biaya (`for-each`).

---

## 6. PANDUAN SKENARIO PENGUJIAN KODE PROGRAM

Pengujian dapat Anda lakukan secara interaktif di terminal dengan skenario-skenario berikut guna mendemonstrasikan keandalan sistem kepada dosen penguji:

### ⚠️ Persiapan Awal
Kompilasi seluruh berkas kode program dengan perintah:
```bash
javac Main.java Menu.java ItemPesanan.java
```
Jalankan program utama:
```bash
java Main
```

---

### 🧪 SKENARIO A: Pembayaran Biasa (Tanpa Potongan Promo / Diskon)
*   **Tujuan**: Menguji alur pemesanan dasar, kalkulasi pajak, dan biaya pelayanan tetap.
*   **Langkah Pengujian**:
    1. Pilih menu `1` (Menu Pelanggan).
    2. Masukkan pesanan: `Nasi Goreng Spesial` (Harga Rp 25.000,-).
    3. Masukkan kuantitas: `1` porsi.
    4. Masukkan pesanan berikutnya: `selesai`.
*   **Analisis Struk di Layar**:
    *   Subtotal Kotor = Rp 25.000,- (di bawah batas promo Rp 50.000 dan diskon Rp 100.000, maka tidak ada diskon/promo).
    *   Pajak PPN 10% = 10% dari Rp 25.000 = Rp 2.500,-.
    *   Biaya Pelayanan = Rp 20.000,-.
    *   **Total Akhir Pembayaran** = Rp 25.000 + Rp 2.500 + Rp 20.000 = **Rp 47.500,-**.

---

### 🧪 SKENARIO B: Pengujian Promo Beli 1 Gratis 1 Minuman (Total > Rp 50.000,-)
*   **Tujuan**: Menguji aktivasi promo kelipatan 2 gratis 1 untuk minuman saat subtotal kotor melebihi Rp 50.000,-.
*   **Langkah Pengujian**:
    1. Pilih menu `1` (Menu Pelanggan).
    2. Masukkan pesanan: `Ayam Bakar Taliwang` (Harga Rp 35.000,-). Kuantitas: `1` porsi.
    3. Masukkan pesanan: `Es Teh Manis` (Kategori Minuman, Harga Rp 6.000,-). Kuantitas: `3` gelas.
    4. Masukkan pesanan berikutnya: `selesai`.
*   **Analisis Struk di Layar**:
    *   Subtotal Kotor = Rp 35.000 + (3 * Rp 6.000) = Rp 53.000,-. (Memenuhi syarat > Rp 50.000).
    *   Karena syarat terpenuhi, item `Es Teh Manis` mendapatkan promo Beli 1 Gratis 1.
    *   Kuantitas gratis = 3 / 2 = 1 gelas gratis. Potongan promo minuman = -Rp 6.000,-.
    *   Subtotal Bersih = Rp 53.000 - Rp 6.000 = Rp 47.000,-.
    *   Pajak PPN 10% = Rp 4.700,-.
    *   Pelayanan = Rp 20.000,-.
    *   **Total Akhir Pembayaran** = Rp 47.000 + Rp 4.700 + Rp 20.000 = **Rp 71.700,-**.

---

### 🧪 SKENARIO C: Pengujian Diskon Belanja 10% (Total > Rp 100.000,-)
*   **Tujuan**: Menguji pemotongan diskon belanja tambahan sebesar 10% saat subtotal bersih melebihi Rp 100.000,-.
*   **Langkah Pengujian**:
    1. Pilih menu `1` (Menu Pelanggan).
    2. Masukkan pesanan: `Ayam Bakar Taliwang`. Kuantitas: `3` porsi.
    3. Masukkan pesanan berikutnya: `selesai`.
*   **Analisis Struk di Layar**:
    *   Subtotal Kotor = 3 * Rp 35.000 = Rp 105.000,-.
    *   Karena subtotal > Rp 100.000, diskon 10% diaktifkan.
    *   Diskon 10% = 10% dari Rp 105.000 = -Rp 10.500,-.
    *   Subtotal Bersih = Rp 105.000 - Rp 10.500 = Rp 94.500,-.
    *   Pajak PPN 10% = Rp 9.450,-.
    *   Pelayanan = Rp 20.000,-.
    *   **Total Akhir Pembayaran** = Rp 94.500 + Rp 9.450 + Rp 20.000 = **Rp 123.950,-**.

---

### 🧪 SKENARIO D: Pengujian Keandalan Validasi Input (Anti-Crash)
*   **Tujuan**: Menguji bahwa program menolak input salah secara tangguh dan tidak akan crash.
*   **Langkah Pengujian**:
    1. Pilih menu `1` (Menu Pelanggan).
    2. Ketik nama menu asal: `Es Dawet` (Menu ini tidak ada di daftar awal).
        *   *Ekspektasi*: Program mencetak `❌ Menu tidak ditemukan!...` dan meminta input ulang tanpa menutup sesi.
    3. Pilih salah satu menu valid, misalnya: `Jus Alpukat`.
    4. Saat ditanya jumlah porsi, ketik huruf: `lima`.
        *   *Ekspektasi*: Program menangani error penulisan angka, mencetak `❌ Masukan tidak valid! Harap masukkan angka bulat.` dan meminta input jumlah kembali secara aman.

---

### 🧪 SKENARIO E: Pengujian Manajemen Menu Pemilik (Tambah, Ubah Harga, dan Hapus)
*   **Tujuan**: Menguji manipulasi array dinamis pada daftar menu utama restoran.
*   **Langkah Pengujian**:
    1. Pilih menu `2` (Pengelolaan Menu).
    2. Pilih aksi `1` (Tambah Menu Baru).
        *   Kategori: `Makanan`
        *   Nama Menu Baru: `Soto Lamongan`
        *   Harga Menu: `18000`
        *   Tambah menu baru lagi?: `Tidak`
    3. Kembali ke Menu Pelanggan (`1`), pastikan `Soto Lamongan` sekarang terdaftar di kategori Makanan dan siap dipesan!
    4. Masuk kembali ke Pengelolaan Menu (`2`), pilih aksi `2` (Ubah Harga Menu).
        *   Masukkan nomor menu milik `Soto Lamongan` (indeks terakhir).
        *   Masukkan harga baru: `20000`
        *   Konfirmasi perubahan harga?: `Tidak` (Batalkan dahulu). Pastikan harga menu tidak berubah.
        *   Ulangi langkah, masukkan harga baru: `20000`, lalu konfirmasi: `Ya`. Pastikan harga menu telah diperbarui.
    5. Pilih aksi `3` (Hapus Menu).
        *   Masukkan nomor menu milik `Soto Lamongan`.
        *   Konfirmasi penghapusan?: `Ya`.
        *   Pastikan menu tersebut hilang sepenuhnya dari daftar menu utama restoran!
