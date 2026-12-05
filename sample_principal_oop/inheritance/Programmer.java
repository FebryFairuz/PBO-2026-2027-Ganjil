package sample_principal_oop.inheritance;

public class Programmer extends Pegawai {
    private String bahasa;

    public Programmer(String nama, double gajiPokok, String bahasa) {
        super(nama, gajiPokok);
        this.bahasa = bahasa;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo(); // memakai versi milik class induk dulu
        System.out.println("  Bahasa pemrograman: " + bahasa);
    }

    public void ngoding() {
        System.out.println(getNama() + " sedang ngoding " + bahasa + ".");
    }
}
