package sample_1;

public class Main {

    public static void main(String[] args) {
        System.out.println("hello");

        Mobil sedan = new Mobil("Avanza", 100, "Merah");

        System.out.println("Mobil saya warna " + sedan.getWarna());
        System.out.println("Kecepatan mobil saya " + sedan.getKecepatan());
        System.out.println("Merk mobil saya " + sedan.getMerek() + "\n");

        Mobil truk = new Mobil("Hino", 500, "Putih"); // pengisian melui contractor => setter
        truk.setMerek("Toyota");
        System.out.println("Truk saya warna " + truk.getWarna());
        System.out.println("Kecepatan truk saya " + truk.getKecepatan());
        System.out.println("Merk truk saya " + truk.getMerek());
    }
}