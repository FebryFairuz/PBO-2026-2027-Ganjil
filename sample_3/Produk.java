package sample_3;

/**
 * ABSTRACTION + ENCAPSULATION
 * - abstract: Produk hanya "konsep umum", tidak bisa di-new langsung.
 * - private + getter: data produk tidak bisa diubah sembarangan dari luar.
 */
public abstract class Produk {
    private String kode;
    private String nama;
    private double harga;
    private int stok;

    public Produk(String kode, String nama, double harga, int stok) {
        this.kode = kode;
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    public String getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public double getHarga() {
        return harga;
    }

    public int getStok() {
        return stok;
    }

    // Stok hanya bisa dikurangi lewat method ini, dengan validasi
    public void kurangiStok(int jumlah) {
        if (jumlah <= 0 || jumlah > stok) {
            throw new IllegalArgumentException("Stok " + nama + " tidak mencukupi");
        }
        stok -= jumlah;
    }

    // Method abstrak: setiap jenis produk punya aturan sendiri
    public abstract String getKategori();

    public abstract double hitungBiayaTambahan(int jumlah);
}
