/**
 * [PETUNJUK PENGERJAAN 1: Buatlah sebuah kelas 'Menu' untuk merepresentasikan menu dengan atributnya]
 * [INDIKATOR 1: Mengimplementasikan penggunaan tipe data, variabel, identifier, dan keyword pada class]
 */
public class Menu {
    // [INDIKATOR 1: Menggunakan tipe data String dan double serta access modifier private (Keyword)]
    private String nama;
    private double harga;
    private String kategori; // "Makanan" atau "Minuman"

    /**
     * [INDIKATOR 1: Keyword 'this' untuk merujuk pada atribut objek]
     * Constructor untuk instansiasi objek Menu baru.
     */
    public Menu(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }

    // Getter untuk Nama (Identifier yang deskriptif)
    public String getNama() {
        return nama;
    }

    // Setter untuk Nama
    public void setNama(String nama) {
        this.nama = nama;
    }

    // Getter untuk Harga
    public double getHarga() {
        return harga;
    }

    // Setter untuk Harga
    public void setHarga(double harga) {
        this.harga = harga;
    }

    // Getter untuk Kategori
    public String getKategori() {
        return kategori;
    }

    // Setter untuk Kategori
    public void setKategori(String kategori) {
        this.kategori = kategori;
    }
}
