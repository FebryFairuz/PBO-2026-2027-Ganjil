package sample_3;

/** Helper untuk menampilkan angka dalam format Rupiah, mis. Rp15.000 */
public class Format {
    public static String rupiah(double nilai) {
        return "Rp" + String.format("%,.0f", nilai).replace(',', '.');
    }
}
