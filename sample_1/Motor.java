package sample_1;

public class Motor extends Kendaraan{
    private int jml_roda;
    

    public Motor(String merek, int kecepatan, String warna, int jml_roda) {
        super(merek, kecepatan, warna);
        this.jml_roda = jml_roda;
    }

    public int getJml_roda() {
        return jml_roda;
    }

    public void setJml_roda(int jml_roda) {
        this.jml_roda = jml_roda;
    }

    
}
