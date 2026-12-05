package sample_3;

/**
 * INHERITANCE: ProdukFisik mewarisi Produk.
 * POLYMORPHISM: biaya tambahan = ongkir berdasarkan berat.
 */
public class ProdukFisik extends Produk {
    private static final double ONGKIR_PER_KG = 10_000;
    private double beratKg;

    public ProdukFisik(String kode, String nama, double harga, int stok, double beratKg) {
        super(kode, nama, harga, stok);
        this.beratKg = beratKg;
    }

    public double getBeratKg() {
        return beratKg;
    }

    @Override
    public String getKategori() {
        return "Fisik (" + beratKg + " kg)";
    }

    @Override
    public double hitungBiayaTambahan(int jumlah) {
        return Math.ceil(beratKg * jumlah) * ONGKIR_PER_KG;
    }
}
