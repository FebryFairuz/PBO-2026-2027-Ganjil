package sample_principal_oop.polymorphism;

public class Anjing extends Hewan {
    public Anjing(String nama) {
        super(nama);
    }

    @Override
    public void suara() {
        System.out.println(getNama() + " si anjing: Guk guk!");
    }
}
