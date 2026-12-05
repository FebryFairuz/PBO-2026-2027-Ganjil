package sample_3;

/** Satu baris di keranjang: produk + jumlah yang dibeli. */
public class ItemKeranjang {
    private Produk produk;
    private int jumlah;

    public ItemKeranjang(Produk produk, int jumlah) {
        this.produk = produk;
        this.jumlah = jumlah;
    }

    public Produk getProduk() {
        return produk;
    }

    public int getJumlah() {
        return jumlah;
    }

    public void tambahJumlah(int tambahan) {
        this.jumlah += tambahan;
    }

    public double getSubtotal() {
        return produk.getHarga() * jumlah;
    }

    // POLYMORPHISM: tidak peduli fisik/digital, cukup panggil hitungBiayaTambahan()
    public double getBiayaTambahan() {
        return produk.hitungBiayaTambahan(jumlah);
    }

    public double getTotal() {
        return getSubtotal() + getBiayaTambahan();
    }
}
