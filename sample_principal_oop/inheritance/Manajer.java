package sample_principal_oop.inheritance;

/**
 * Manajer MEWARISI Pegawai (extends): otomatis punya nama, gajiPokok,
 * getNama(), tampilkanInfo(), dst. Lalu menambah atribut tunjangan.
 */
public class Manajer extends Pegawai {
    private double tunjangan;

    public Manajer(String nama, double gajiPokok, double tunjangan) {
        super(nama, gajiPokok); // memanggil constructor Pegawai
        this.tunjangan = tunjangan;
    }

    @Override
    public double hitungGaji() {
        return getGajiPokok() + tunjangan;
    }

    // Method tambahan yang hanya dimiliki Manajer
    public void pimpinRapat() {
        System.out.println(getNama() + " sedang memimpin rapat.");
    }
}
