package sample_principal_oop.encapsulation;

public class Mobil extends Kendaraan {
    private int jml;

    public Mobil(String merek, int kecepatan, String warna, int jml) {
        super(merek, kecepatan, warna);
        this.jml = jml;
    }

    public int getJml() {
        return jml;
    }

    public void setJml(int jml) {
        this.jml = jml;
    }

}
