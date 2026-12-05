package sample_principal_oop.polymorphism;

/**
 * POLYMORPHISM ("banyak bentuk"): satu method yang sama, suara(),
 * menghasilkan perilaku berbeda tergantung objek aslinya.
 */
public class Hewan {
    private String nama;

    public Hewan(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }

    public void suara() {
        System.out.println(nama + " bersuara...");
    }
}
