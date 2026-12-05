package sample_principal_oop.encapsulation;

public class Kendaraan {
    private String merek;
    private int kecepatan;
    private String warna;

    public Kendaraan(String merek, int kecepatan, String warna) {
        this.merek = merek;
        this.kecepatan = kecepatan;
        this.warna = warna;
    }

    public String getMerek() {
        return merek;
    }
    public void setMerek(String merek) {
        this.merek = merek;
    }
    public int getKecepatan() {
        return kecepatan;
    }
    public void setKecepatan(int kecepatan) {
        this.kecepatan = kecepatan;
    }
    public String getWarna() {
        return warna;
    }
    public void setWarna(String warna) {
        this.warna = warna;
    }

}
