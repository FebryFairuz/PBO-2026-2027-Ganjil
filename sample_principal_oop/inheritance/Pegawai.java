package sample_principal_oop.inheritance;

/**
 * INHERITANCE: Pegawai adalah class induk (superclass).
 * Atribut dan method di sini diwariskan ke Manajer dan Programmer.
 */
public class Pegawai {
    private String nama;
    private double gajiPokok;

    public Pegawai(String nama, double gajiPokok) {
        this.nama = nama;
        this.gajiPokok = gajiPokok;
    }

    public String getNama() {
        return nama;
    }

    public double getGajiPokok() {
        return gajiPokok;
    }

    public double hitungGaji() {
        return gajiPokok;
    }

    public void tampilkanInfo() {
        System.out.println("Nama: " + nama + ", Gaji: Rp" + String.format("%,.0f", hitungGaji()));
    }
}
