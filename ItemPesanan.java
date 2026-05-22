/**
 * [PETUNJUK PENGERJAAN 4: Pergunakan Array dalam mengelola pesanan pelanggan]
 * Kelas ItemPesanan ini menjadi tipe data objek penyusun array pesanan pelanggan.
 */
public class ItemPesanan {
    private Menu menu; // Menyimpan referensi objek Menu yang dipesan
    private int jumlah; // Menyimpan kuantitas porsi/gelas yang dipesan

    /**
     * Constructor untuk instansiasi objek ItemPesanan.
     */
    public ItemPesanan(Menu menu, int jumlah) {
        this.menu = menu;
        this.jumlah = jumlah;
    }

    // Getter untuk Menu
    public Menu getMenu() {
        return menu;
    }

    // Setter untuk Menu
    public void setMenu(Menu menu) {
        this.menu = menu;
    }

    // Getter untuk Jumlah
    public int getJumlah() {
        return jumlah;
    }

    // Setter untuk Jumlah
    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }

    /**
     * [INDIKATOR 2: Mengimplementasikan method untuk menghitung subtotal kotor]
     * Menghitung subtotal kotor untuk item pesanan ini (harga * jumlah).
     * 
     * @return Subtotal kotor
     */
    public double getSubtotalKotor() {
        return menu.getHarga() * jumlah;
    }
}
