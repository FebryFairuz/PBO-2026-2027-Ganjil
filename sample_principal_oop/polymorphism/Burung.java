package sample_principal_oop.polymorphism;

public class Burung extends Hewan {
    public Burung(String nama) {
        super(nama);
    }

    @Override
    public void suara() {
        System.out.println(getNama() + " si burung: Cuit cuit!");
    }
}
