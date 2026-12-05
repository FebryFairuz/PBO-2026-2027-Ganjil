package sample_principal_oop.abstraction;

/**
 * ABSTRACTION: class abstrak hanya mendefinisikan "APA" yang bisa dilakukan,
 * sedangkan "BAGAIMANA" caranya diserahkan ke subclass.
 * Class abstrak tidak bisa dibuat objeknya langsung: new BangunDatar(...) -> error.
 */
public abstract class BangunDatar {
    private String nama;

    public BangunDatar(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }

    // Method abstrak: tanpa isi, WAJIB di-override oleh subclass
    public abstract double hitungLuas();

    public abstract double hitungKeliling();

    // Method biasa (konkret): bisa langsung dipakai semua subclass
    public void tampilkanInfo() {
        System.out.println(nama + " -> luas = " + String.format("%.2f", hitungLuas())
                + ", keliling = " + String.format("%.2f", hitungKeliling()));
    }
}
