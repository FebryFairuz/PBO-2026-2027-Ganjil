package sample_1;

public class Mobil extends Kendaraan{

    public Mobil(String merek, int kecepatan, String warna) {
         super(merek, kecepatan, warna);
    }

    private int jml;

    public int getJml() {
        return jml;
    }

    public void setJml(int jml) {
        this.jml = jml;
    }
    
}
