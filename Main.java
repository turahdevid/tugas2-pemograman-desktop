import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Scanner;

/**
 * [PETUNJUK PENGERJAAN 2: Buatlah sebuah kelas utama 'Main' yang memiliki berbagai method]
 * [INDIKATOR 1: Mampu mengimplementasikan variabel, identifier, tipe data, dan keyword pada method]
 */
public class Main {
    
    // [POIN TUGAS 1: Input Menu Restoran - Data menu makanan dan minuman disimpan dalam sebuah Array]
    // [PETUNJUK 4: Pergunakan Array dalam mengelola menu restoran]
    private static Menu[] daftarMenu;

    public static void main(String[] args) {
        // [INDIKATOR 1: Keyword 'new' untuk instansiasi Scanner]
        Scanner scanner = new Scanner(System.in);
        inisialisasiMenu();

        // [INDIKATOR 4: Perulangan 'while' untuk menjaga program tetap berjalan (Menu Utama)]
        boolean berjalan = true;
        while (berjalan) {
            tampilkanBannerRestoran();
            
            // [POIN TUGAS 5: Manajemen Menu Aplikasi - Terdapat dua menu utama dan navigasi kembali]
            System.out.println("=========================================");
            System.out.println("            MENU UTAMA APLIKASI          ");
            System.out.println("=========================================");
            System.out.println(" 1. Menu Pelanggan (Pemesanan)");
            System.out.println(" 2. Pengelolaan Menu (Pemilik Restoran)");
            System.out.println(" 3. Keluar Aplikasi");
            System.out.println("-----------------------------------------");
            
            // Mengambil input interaktif dengan validasi angka bulat (1 sampai 3)
            int pilihan = readInt(scanner, "Pilih Menu Utama (1-3): ", 1, 3);
            
            // [INDIKATOR 3: Struktur keputusan 'switch-case' untuk navigasi menu utama]
            switch (pilihan) {
                case 1:
                    // Membuka menu pesanan pelanggan
                    prosesPemesanan(scanner);
                    break;
                case 2:
                    // Membuka menu pengelolaan pemilik restoran
                    kelolaMenu(scanner);
                    break;
                case 3:
                    // Mengubah state loop untuk keluar
                    berjalan = false;
                    System.out.println("\nTerima kasih telah menggunakan aplikasi restoran kami. Sampai jumpa!");
                    break;
            }
        }
        scanner.close();
    }

    /**
     * [POIN TUGAS 1 & PETUNJUK 1: Minimal terdapat 4 menu dari masing-masing kategori menu]
     */
    private static void inisialisasiMenu() {
        // Mengisi array daftarMenu dengan minimal 4 Makanan dan 4 Minuman bawaan awal
        daftarMenu = new Menu[] {
            new Menu("Nasi Goreng Spesial", 25000, "Makanan"),
            new Menu("Mie Goreng Seafood", 28000, "Makanan"),
            new Menu("Ayam Bakar Taliwang", 35000, "Makanan"),
            new Menu("Sate Ayam Madura", 30000, "Makanan"),
            new Menu("Es Teh Manis", 6000, "Minuman"),
            new Menu("Es Jeruk Peras", 8000, "Minuman"),
            new Menu("Jus Alpukat", 15000, "Minuman"),
            new Menu("Kopi Susu Aren", 12000, "Minuman")
        };
    }

    /**
     * Menampilkan banner restoran estetik.
     */
    private static void tampilkanBannerRestoran() {
        System.out.println("\n╔═════════════════════════════════════════╗");
        System.out.println("║          RESTORAN CITRA RASA            ║");
        System.out.println("║    Cita Rasa Nusantara yang Otentik    ║");
        System.out.println("╚═════════════════════════════════════════╝");
    }

    /**
     * [PETUNJUK 2: Format menampilkan data menu dikelompokkan berdasarkan kategori]
     * [INDIKATOR 4: Menggunakan perulangan 'for-each' untuk menampilkan daftar menu]
     */
    private static void tampilkanDaftarMenu() {
        System.out.println("\n=========================================");
        System.out.println("            DAFTAR MENU RESTORAN         ");
        System.out.println("=========================================");
        
        // Tampilkan Makanan
        System.out.println("\n[ KATEGORI: MAKANAN ]");
        System.out.printf("  %-4s %-25s %-12s\n", "No.", "Nama Menu", "Harga");
        System.out.println("  ---------------------------------------");
        int nomor = 1;
        
        // Perulangan for-each untuk menyaring menu dengan kategori "Makanan"
        for (Menu m : daftarMenu) {
            // [INDIKATOR 3: Struktur keputusan 'if' untuk mencocokkan kategori]
            if (m.getKategori().equalsIgnoreCase("Makanan")) {
                System.out.printf("  %-4d %-25s %-12s\n", nomor, m.getNama(), formatRupiah(m.getHarga()));
            }
            nomor++;
        }

        // Tampilkan Minuman
        System.out.println("\n[ KATEGORI: MINUMAN ]");
        System.out.printf("  %-4s %-25s %-12s\n", "No.", "Nama Menu", "Harga");
        System.out.println("  ---------------------------------------");
        nomor = 1;
        
        // Perulangan for-each untuk menyaring menu dengan kategori "Minuman"
        for (Menu m : daftarMenu) {
            // [INDIKATOR 3: Struktur keputusan 'if' untuk mencocokkan kategori]
            if (m.getKategori().equalsIgnoreCase("Minuman")) {
                System.out.printf("  %-4d %-25s %-12s\n", nomor, m.getNama(), formatRupiah(m.getHarga()));
            }
            nomor++;
        }
        System.out.println("=========================================");
    }

    /**
     * [POIN TUGAS 2: Pemesanan - Memungkinkan pelanggan memesan item tidak terbatas hingga input 'selesai']
     * [PETUNJUK 4: Pergunakan Array dalam mengelola pesanan pelanggan]
     */
    private static void prosesPemesanan(Scanner scanner) {
        // Inisialisasi array kosong untuk menyimpan daftar pesanan pelanggan secara dinamis
        ItemPesanan[] daftarPesanan = new ItemPesanan[0];
        
        tampilkanDaftarMenu();
        System.out.println("\nKetikan nama menu dengan tepat atau masukkan nomor menu untuk memesan.");
        System.out.println("Ketik 'selesai' jika Anda sudah selesai memesan.");
        
        // [INDIKATOR 4: Perulangan 'while (true)' agar pelanggan bisa memesan sebanyak-banyaknya]
        while (true) {
            System.out.print("\nMasukkan pesanan Anda: ");
            String input = scanner.nextLine().trim();
            
            // [INDIKATOR 3: Struktur keputusan 'if' untuk mendeteksi kata kunci berhenti 'selesai']
            if (input.equalsIgnoreCase("selesai")) {
                break;
            }
            
            // Cek apakah teks/nilai berada di dalam daftar menu
            Menu menuTerpilih = cariMenu(input);
            
            // [POIN TUGAS 2 (Catatan): Jika input di luar menu, sistem terus meminta input kembali]
            if (menuTerpilih == null) {
                System.out.println("❌ Menu tidak ditemukan! Mohon masukkan nama menu atau nomor yang valid sesuai daftar.");
                continue; // Mengulang loop pemesanan kembali ke atas
            }
            
            // Tanyakan jumlah porsi pesanan dengan validasi input minimum 1 porsi
            int jumlah = readInt(scanner, "Masukkan jumlah porsi/gelas untuk " + menuTerpilih.getNama() + ": ", 1, 100);
            
            // [INDIKATOR 2: Menggunakan Array dalam method - menambah item pesanan baru ke array secara dinamis]
            daftarPesanan = tambahItemPesanan(daftarPesanan, new ItemPesanan(menuTerpilih, jumlah));
            System.out.println("✔️ Berhasil menambahkan " + jumlah + "x " + menuTerpilih.getNama() + " ke pesanan.");
        }
        
        // [INDIKATOR 3: Struktur keputusan 'if-else' untuk mengecek apakah ada item yang dipesan]
        if (daftarPesanan.length > 0) {
            // [POIN TUGAS 3 & 4: Hitung total biaya dan cetak struk pesanan]
            hitungDanCetakStruk(scanner, daftarPesanan);
        } else {
            System.out.println("\nAnda belum memesan apapun. Kembali ke menu utama.");
        }
    }

    /**
     * [INDIKATOR 2: Implementasi String dalam method untuk melakukan pencarian nama menu]
     */
    private static Menu cariMenu(String input) {
        // Coba cari berdasarkan nomor index menu
        try {
            int index = Integer.parseInt(input);
            if (index >= 1 && index <= daftarMenu.length) {
                return daftarMenu[index - 1];
            }
        } catch (NumberFormatException e) {
            // Jika bukan angka, cari berdasarkan nama
        }
        
        // Cari berdasarkan nama secara case-insensitive menggunakan String equalsIgnoreCase
        for (Menu m : daftarMenu) {
            if (m.getNama().equalsIgnoreCase(input)) {
                return m;
            }
        }
        
        return null; // Mengembalikan null jika tidak ditemukan
    }

    /**
     * [INDIKATOR 2: Manipulasi Array objek di dalam method dengan resizing manual]
     */
    private static ItemPesanan[] tambahItemPesanan(ItemPesanan[] arrayLama, ItemPesanan itemBaru) {
        // Cek jika menu tersebut sudah pernah diorder, cukup update kuantitas/jumlahnya saja
        for (ItemPesanan item : arrayLama) {
            if (item.getMenu().getNama().equalsIgnoreCase(itemBaru.getMenu().getNama())) {
                item.setJumlah(item.getJumlah() + itemBaru.getJumlah());
                return arrayLama;
            }
        }

        // [INDIKATOR 4: Perulangan 'for' biasa untuk menyalin isi array lama ke array baru berukuran + 1]
        ItemPesanan[] arrayBaru = new ItemPesanan[arrayLama.length + 1];
        for (int i = 0; i < arrayLama.length; i++) {
            arrayBaru[i] = arrayLama[i];
        }
        arrayBaru[arrayLama.length] = itemBaru; // Menyisipkan item baru di akhir array
        return arrayBaru;
    }

    /**
     * [POIN TUGAS 3: Menghitung Total Biaya - Diskon 10% (Subtotal > 100rb) & Beli 1 Gratis 1 Minuman (Subtotal > 50rb)]
     * [POIN TUGAS 4: Mencetak Struk Pesanan - Menampilkan rincian, pajak, pelayanan, diskon, dan total akhir]
     * [PETUNJUK 5: Pergunakan struktur keputusan dalam perhitungan total biaya dan struk]
     */
    private static void hitungDanCetakStruk(Scanner scanner, ItemPesanan[] daftarPesanan) {
        double subtotal = 0;
        double totalPromoMinuman = 0;
        
        // [INDIKATOR 4: Perulangan 'for-each' untuk menghitung subtotal kotor awal]
        for (ItemPesanan item : daftarPesanan) {
            subtotal += item.getSubtotalKotor();
        }
        
        // [POIN TUGAS 3: Kelayakan promo Beli 1 Gratis 1 Minuman jika total subtotal pesanan > Rp 50.000]
        // [INDIKATOR 3: Struktur keputusan 'if' (if-else jika dibutuhkan)]
        boolean layakPromoMinuman = subtotal > 50000;
        
        System.out.println("\n=======================================================");
        System.out.println("                   STRUK PEMBAYARAN                    ");
        System.out.println("                 RESTORAN CITRA RASA                   ");
        System.out.println("=======================================================");
        System.out.printf("%-22s %-8s %-10s %-12s\n", "Item Pesanan", "Jumlah", "Harga Satuan", "Subtotal");
        System.out.println("-------------------------------------------------------");
        
        // Iterasi cetak item per item pesanan
        for (ItemPesanan item : daftarPesanan) {
            Menu m = item.getMenu();
            double subtotalKotor = item.getSubtotalKotor();
            System.out.printf("%-22s %-8d %-12s %-12s\n", 
                m.getNama(), 
                item.getJumlah(), 
                formatRupiah(m.getHarga()), 
                formatRupiah(subtotalKotor)
            );
            
            // [POIN TUGAS 3: Hitung promo Beli 1 Gratis 1 per item kategori Minuman]
            // [INDIKATOR 3: Logika bersarang 'nested-if']
            if (layakPromoMinuman && m.getKategori().equalsIgnoreCase("Minuman")) {
                int jumlahGratis = item.getJumlah() / 2; // Setiap 2 porsi, gratis 1 porsi
                if (jumlahGratis > 0) {
                    double potonganItem = jumlahGratis * m.getHarga();
                    totalPromoMinuman += potonganItem;
                    System.out.printf("  * Promo Beli 1 Gratis 1 (%dx Gratis)         -%-12s\n", 
                        jumlahGratis, 
                        formatRupiah(potonganItem)
                    );
                }
            }
        }
        System.out.println("-------------------------------------------------------");
        System.out.printf("%-41s %-12s\n", "Subtotal Kotor:", formatRupiah(subtotal));
        
        if (totalPromoMinuman > 0) {
            System.out.printf("%-41s -%-12s\n", "Total Potongan Promo Minuman:", formatRupiah(totalPromoMinuman));
        }
        
        // Subtotal setelah dipotong promo minuman
        double subtotalSetelahPromo = subtotal - totalPromoMinuman;
        
        // [POIN TUGAS 3: Hitung diskon 10% jika subtotal setelah promo melebihi Rp 100.000]
        double diskon10 = 0;
        if (subtotalSetelahPromo > 100000) {
            diskon10 = 0.10 * subtotalSetelahPromo;
            System.out.printf("%-41s -%-12s (10%%)\n", "Diskon Belanja > Rp 100.000:", formatRupiah(diskon10));
        }
        
        // Total bersih setelah semua potongan diskon & promo minuman
        double totalSetelahDiskon = subtotalSetelahPromo - diskon10;
        
        // [POIN TUGAS 3: Total biaya ditambahkan biaya pajak 10% dan pelayanan Rp 20.000]
        double pajak = 0.10 * totalSetelahDiskon;
        double biayaPelayanan = 20000;
        
        double totalAkhir = totalSetelahDiskon + pajak + biayaPelayanan;
        
        System.out.printf("%-41s %-12s\n", "Pajak Pertambahan Nilai (10%):", formatRupiah(pajak));
        System.out.printf("%-41s %-12s\n", "Biaya Pelayanan Restoran:", formatRupiah(biayaPelayanan));
        System.out.println("=======================================================");
        System.out.printf("%-41s %-12s\n", "TOTAL AKHIR PEMBAYARAN:", formatRupiah(totalAkhir));
        System.out.println("=======================================================");
        
        // [POIN TUGAS 4: Tampilkan informasi promosi yang aktif di bagian bawah struk]
        if (layakPromoMinuman || subtotal > 100000) {
            System.out.println("\nCatatan Penawaran Spesial yang Anda Dapatkan:");
            if (layakPromoMinuman) {
                System.out.println("✓ Penawaran Beli 1 Gratis 1 Minuman Aktif (Total > Rp 50.000)");
            }
            if (subtotalSetelahPromo > 100000) {
                System.out.println("✓ Diskon 10% Aktif (Total belanja bersih > Rp 100.000)");
            }
            System.out.println("-------------------------------------------------------");
        }
        
        System.out.println("\nTekan ENTER untuk kembali ke menu utama...");
        scanner.nextLine();
    }

    /**
     * [POIN TUGAS 5: Manajemen Menu Aplikasi - Alur menu pengelolaan untuk pemilik restoran]
     */
    private static void kelolaMenu(Scanner scanner) {
        boolean diMenuKelola = true;
        // [INDIKATOR 4: Perulangan 'while' agar pemilik tetap di menu pengelolaan hingga memilih kembali]
        while (diMenuKelola) {
            System.out.println("\n=========================================");
            System.out.println("         MENU PENGELOLAAN RESTORAN       ");
            System.out.println("=========================================");
            System.out.println(" 1. Tambah Menu Baru");
            System.out.println(" 2. Ubah Harga Menu");
            System.out.println(" 3. Hapus Menu");
            System.out.println(" 4. Kembali ke Menu Utama");
            System.out.println("-----------------------------------------");
            
            int pilihan = readInt(scanner, "Pilih Aksi Pengelolaan (1-4): ", 1, 4);
            
            // [INDIKATOR 3: Struktur keputusan 'switch-case' untuk navigasi aksi pengelolaan]
            switch (pilihan) {
                case 1:
                    // Tambah menu restoran baru
                    tambahMenuBaruAlur(scanner);
                    break;
                case 2:
                    // Ubah harga menu restoran
                    ubahHargaMenuAlur(scanner);
                    break;
                case 3:
                    // Hapus menu restoran
                    hapusMenuAlur(scanner);
                    break;
                case 4:
                    // Navigasi kembali ke menu parent (Menu Utama)
                    diMenuKelola = false;
                    break;
            }
        }
    }

    /**
     * [POIN TUGAS 5: Menambahkan menu baru sekaligus secara berulang]
     * [PETUNJUK 6: Pergunakan struktur pengulangan untuk menambahkan beberapa menu baru sekaligus]
     */
    private static void tambahMenuBaruAlur(Scanner scanner) {
        boolean tambahLagi = true;
        // [INDIKATOR 4: Perulangan 'while' untuk menginput beberapa menu baru sekaligus]
        while (tambahLagi) {
            System.out.println("\n--- TAMBAH MENU BARU ---");
            
            String kategori = "";
            // Perulangan validasi input kategori menu
            while (true) {
                System.out.print("Masukkan Kategori Menu (Makanan / Minuman): ");
                kategori = scanner.nextLine().trim();
                // [INDIKATOR 3: Struktur keputusan 'if-else if-else' untuk mengecek validasi kategori]
                if (kategori.equalsIgnoreCase("Makanan") || kategori.equalsIgnoreCase("Minuman")) {
                    kategori = kategori.equalsIgnoreCase("Makanan") ? "Makanan" : "Minuman";
                    break;
                }
                System.out.println("❌ Kategori salah! Harus berupa 'Makanan' atau 'Minuman'.");
            }
            
            String nama = "";
            // Perulangan validasi input nama menu baru agar tidak kosong & tidak duplikat
            while (true) {
                System.out.print("Masukkan Nama Menu Baru: ");
                nama = scanner.nextLine().trim();
                if (nama.isEmpty()) {
                    System.out.println("❌ Nama menu tidak boleh kosong!");
                    continue;
                }
                if (cariMenu(nama) != null) {
                    System.out.println("❌ Nama menu tersebut sudah terdaftar! Gunakan nama lain.");
                    continue;
                }
                break;
            }
            
            double harga = readDouble(scanner, "Masukkan Harga Menu: ", 0.0);
            
            // Instansiasi objek Menu baru dan masukkan ke array secara dinamis
            Menu menuBaru = new Menu(nama, harga, kategori);
            daftarMenu = tambahMenuToArray(daftarMenu, menuBaru);
            System.out.println("✔️ Menu baru '" + nama + "' dengan harga " + formatRupiah(harga) + " berhasil ditambahkan.");
            
            // Konfirmasi perulangan penambahan menu sekaligus
            while (true) {
                System.out.print("\nApakah ingin menambahkan menu baru lagi? (Ya/Tidak): ");
                String konfirmasi = scanner.nextLine().trim();
                if (konfirmasi.equalsIgnoreCase("Ya")) {
                    tambahLagi = true;
                    break;
                } else if (konfirmasi.equalsIgnoreCase("Tidak")) {
                    tambahLagi = false;
                    break;
                }
                System.out.println("❌ Harap masukkan 'Ya' atau 'Tidak'.");
            }
        }
    }

    /**
     * [INDIKATOR 2: Method memproses Array Menu dengan menyalin & menambah ukuran array secara dinamis]
     */
    private static Menu[] tambahMenuToArray(Menu[] arrayLama, Menu menuBaru) {
        Menu[] arrayBaru = new Menu[arrayLama.length + 1];
        for (int i = 0; i < arrayLama.length; i++) {
            arrayBaru[i] = arrayLama[i];
        }
        arrayBaru[arrayLama.length] = menuBaru;
        return arrayBaru;
    }

    /**
     * [POIN TUGAS 5: Mengubah harga menu dengan konfirmasi 'Ya' sebelum dieksekusi]
     */
    private static void ubahHargaMenuAlur(Scanner scanner) {
        tampilkanDaftarMenu();
        System.out.println("\n--- UBAH HARGA MENU ---");
        
        // Menginput nomor menu berdasarkan daftar menu yang tampil
        int nomorMenu = readInt(scanner, "Masukkan nomor menu yang ingin diubah harganya: ", 1, daftarMenu.length);
        Menu menuTerpilih = daftarMenu[nomorMenu - 1];
        
        double hargaBaru = readDouble(scanner, "Masukkan harga baru untuk " + menuTerpilih.getNama() + ": ", 0.0);
        
        // [POIN TUGAS 5: Sebelum dieksekusi, terdapat konfirmasi terlebih dahulu. Jika 'Ya' eksekusi, jika tidak batal]
        while (true) {
            System.out.print("Apakah Anda yakin ingin mengubah harga '" + menuTerpilih.getNama() + 
                               "' dari " + formatRupiah(menuTerpilih.getHarga()) + 
                               " menjadi " + formatRupiah(hargaBaru) + "? (Ya/Tidak): ");
            String konfirmasi = scanner.nextLine().trim();
            
            // [INDIKATOR 3: Struktur keputusan 'if-else if-else' untuk memproses konfirmasi Ya/Tidak]
            if (konfirmasi.equalsIgnoreCase("Ya")) {
                menuTerpilih.setHarga(hargaBaru);
                System.out.println("✔️ Harga menu berhasil diubah!");
                break; // Keluar loop dan kembali ke pengelolaan menu
            } else if (konfirmasi.equalsIgnoreCase("Tidak")) {
                System.out.println("❌ Perubahan harga dibatalkan.");
                break; // Keluar loop dan kembali ke pengelolaan menu
            }
            // [POIN TUGAS 5 (Catatan): Jika input di luar opsi konfirmasi yang valid, sistem terus meminta input kembali]
            System.out.println("❌ Input salah! Harap masukkan 'Ya' atau 'Tidak'.");
        }
    }

    /**
     * [POIN TUGAS 5: Menghapus menu dari restoran dengan konfirmasi 'Ya' sebelum dieksekusi]
     */
    private static void hapusMenuAlur(Scanner scanner) {
        tampilkanDaftarMenu();
        System.out.println("\n--- HAPUS MENU RESTORAN ---");
        
        // Menginput nomor menu berdasarkan daftar menu yang tampil
        int nomorMenu = readInt(scanner, "Masukkan nomor menu yang ingin dihapus: ", 1, daftarMenu.length);
        Menu menuTerpilih = daftarMenu[nomorMenu - 1];
        
        // [POIN TUGAS 5: Konfirmasi sebelum penghapusan dieksekusi]
        while (true) {
            System.out.print("Apakah Anda yakin ingin menghapus menu '" + menuTerpilih.getNama() + 
                               "' dari daftar menu restoran? (Ya/Tidak): ");
            String konfirmasi = scanner.nextLine().trim();
            
            // [INDIKATOR 3: Struktur keputusan 'if-else if-else' untuk mengeksekusi penghapusan]
            if (konfirmasi.equalsIgnoreCase("Ya")) {
                daftarMenu = hapusMenuFromArray(daftarMenu, nomorMenu - 1);
                System.out.println("✔️ Menu berhasil dihapus dari sistem!");
                break;
            } else if (konfirmasi.equalsIgnoreCase("Tidak")) {
                System.out.println("❌ Penghapusan menu dibatalkan.");
                break;
            }
            // [POIN TUGAS 5 (Catatan): Jika input konfirmasi salah, terus meminta input ulang]
            System.out.println("❌ Input salah! Harap masukkan 'Ya' atau 'Tidak'.");
        }
    }

    /**
     * [INDIKATOR 2: Menghapus item dari Array Menu dan mengecilkan ukuran array secara manual]
     */
    private static Menu[] hapusMenuFromArray(Menu[] arrayLama, int indeksHapus) {
        Menu[] arrayBaru = new Menu[arrayLama.length - 1];
        int j = 0;
        for (int i = 0; i < arrayLama.length; i++) {
            if (i == indeksHapus) {
                continue; // Lewati indeks yang dihapus
            }
            arrayBaru[j++] = arrayLama[i];
        }
        return arrayBaru;
    }

    /**
     * Memformat nominal uang menjadi mata uang Rupiah Indonesia secara terstandar.
     */
    public static String formatRupiah(double nominal) {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols();
        symbols.setGroupingSeparator('.');
        symbols.setDecimalSeparator(',');
        DecimalFormat formatter = new DecimalFormat("Rp #,##0", symbols);
        return formatter.format(nominal);
    }

    /**
     * Helper untuk menerima input integer interaktif dengan penanganan error terintegrasi (anti-crash).
     */
    private static int readInt(Scanner scanner, String prompt, int min, int max) {
        int input = 0;
        // [INDIKATOR 4: Perulangan 'while(true)' untuk validasi kebenaran input integer]
        while (true) {
            System.out.print(prompt);
            String inputStr = scanner.nextLine().trim();
            try {
                input = Integer.parseInt(inputStr);
                // [INDIKATOR 3: Memastikan input berada dalam jangkauan nilai valid]
                if (input >= min && input <= max) {
                    break;
                }
                System.out.println("❌ Masukan harus bernilai antara " + min + " dan " + max + "!");
            } catch (NumberFormatException e) {
                System.out.println("❌ Masukan tidak valid! Harap masukkan angka bulat.");
            }
        }
        return input;
    }

    /**
     * Helper untuk menerima input nominal desimal (double) interaktif dengan penanganan error.
     */
    private static double readDouble(Scanner scanner, String prompt, double min) {
        double input = 0;
        // [INDIKATOR 4: Perulangan 'while(true)' untuk validasi kebenaran input double]
        while (true) {
            System.out.print(prompt);
            String inputStr = scanner.nextLine().trim();
            try {
                input = Double.parseDouble(inputStr);
                if (input >= min) {
                    break;
                }
                System.out.println("❌ Masukan tidak boleh kurang dari " + formatRupiah(min) + "!");
            } catch (NumberFormatException e) {
                System.out.println("❌ Masukan tidak valid! Harap masukkan nilai nominal angka.");
            }
        }
        return input;
    }
}
