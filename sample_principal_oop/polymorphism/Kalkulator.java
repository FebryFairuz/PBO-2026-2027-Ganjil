package sample_principal_oop.polymorphism;

/**
 * Polymorphism versi compile-time (OVERLOADING):
 * nama method sama, tapi parameternya berbeda.
 * Java memilih method yang cocok berdasarkan argumen yang dikirim.
 */
public class Kalkulator {
    public int tambah(int a, int b) {
        return a + b;
    }

    public int tambah(int a, int b, int c) {
        return a + b + c;
    }

    public double tambah(double a, double b) {
        return a + b;
    }
}
