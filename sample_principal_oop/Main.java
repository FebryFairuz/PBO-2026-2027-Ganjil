package sample_principal_oop;

import sample_principal_oop.abstraction.BangunDatar;
import sample_principal_oop.abstraction.Lingkaran;
import sample_principal_oop.abstraction.Persegi;
import sample_principal_oop.encapsulation.Mobil;
import sample_principal_oop.inheritance.Manajer;
import sample_principal_oop.inheritance.Pegawai;
import sample_principal_oop.inheritance.Programmer;
import sample_principal_oop.polymorphism.Anjing;
import sample_principal_oop.polymorphism.Burung;
import sample_principal_oop.polymorphism.Hewan;
import sample_principal_oop.polymorphism.Kalkulator;
import sample_principal_oop.polymorphism.Kucing;

public class Main {
    public static void main(String[] args) {
        contohEncapsulation();
        contohInheritance();
        contohAbstraction();
        contohPolymorphism();
    }

    static void contohEncapsulation() {
        System.out.println("=== 1. ENCAPSULATION ===");
        Mobil x = new Mobil("Avanza", 100, "Merah", 1);
        // Atribut private tidak bisa diakses langsung (x.merek -> error),
        // harus lewat getter/setter.
        System.out.println("Merk " + x.getMerek() + ", jumlah " + x.getJml());
        x.setMerek("Xenia");
        System.out.println("Setelah setMerek: " + x.getMerek());
        System.out.println();
    }

    static void contohInheritance() {
        System.out.println("=== 2. INHERITANCE ===");
        Pegawai budi = new Pegawai("Budi", 5_000_000);
        Manajer sari = new Manajer("Sari", 10_000_000, 3_000_000);
        Programmer andi = new Programmer("Andi", 8_000_000, "Java");

        budi.tampilkanInfo();
        sari.tampilkanInfo();   // method warisan dari Pegawai
        sari.pimpinRapat();     // method milik Manajer sendiri
        andi.tampilkanInfo();   // versi override yang memanggil super.tampilkanInfo()
        andi.ngoding();
        System.out.println();
    }

    static void contohAbstraction() {
        System.out.println("=== 3. ABSTRACTION ===");
        // BangunDatar b = new BangunDatar("X"); // ERROR: class abstrak tidak bisa di-new
        BangunDatar persegi = new Persegi(5);
        BangunDatar lingkaran = new Lingkaran(7);

        // Main tidak perlu tahu rumus luasnya, cukup panggil hitungLuas()
        persegi.tampilkanInfo();
        lingkaran.tampilkanInfo();
        System.out.println();
    }

    static void contohPolymorphism() {
        System.out.println("=== 4. POLYMORPHISM ===");

        System.out.println("\n-- Overriding (runtime) --");
        // Variabel bertipe Hewan, tapi objek aslinya berbeda-beda
        Hewan[] daftarHewan = {
            new Kucing("Tom"),
            new Anjing("Doggy"),
            new Burung("Kenari"),
            new Hewan("Hewan misterius")
        };
        for (Hewan h : daftarHewan) {
            h.suara(); // method yang sama, hasil berbeda
        }

        System.out.println("\n-- Overloading (compile-time) --");
        Kalkulator k = new Kalkulator();
        System.out.println("tambah(2, 3)       = " + k.tambah(2, 3));
        System.out.println("tambah(2, 3, 4)    = " + k.tambah(2, 3, 4));
        System.out.println("tambah(2.5, 3.5)   = " + k.tambah(2.5, 3.5));
    }
}
