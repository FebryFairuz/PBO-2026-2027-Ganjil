package sample_3;

/**
 * INHERITANCE: ProdukDigital mewarisi Produk.
 * POLYMORPHISM: tidak ada ongkir, hanya biaya layanan tetap per item.
 */
public class ProdukDigital extends Produk {
    private static final double BIAYA_LAYANAN = 2_000;

    public ProdukDigital(String kode, String nama, double harga, int stok) {
        super(kode, nama, harga, stok);
    }

    @Override
    public String getKategori() {
        return "Digital";
    }

    @Override
    public double hitungBiayaTambahan(int jumlah) {
        return BIAYA_LAYANAN * jumlah;
    }
}
