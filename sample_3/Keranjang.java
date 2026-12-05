package sample_3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * ENCAPSULATION: daftar item disimpan private.
 * Dari luar hanya bisa tambah/hapus/checkout lewat method yang sudah divalidasi.
 */
public class Keranjang {
    private final List<ItemKeranjang> items = new ArrayList<>();

    public List<ItemKeranjang> getItems() {
        return Collections.unmodifiableList(items); // tidak bisa diubah dari luar
    }

    public void tambah(Produk produk, int jumlah) {
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah harus lebih dari 0");
        }
        ItemKeranjang itemLama = cari(produk);
        int sudahDiKeranjang = (itemLama == null) ? 0 : itemLama.getJumlah();
        if (sudahDiKeranjang + jumlah > produk.getStok()) {
            throw new IllegalArgumentException("Stok " + produk.getNama() + " hanya " + produk.getStok()
                    + " (di keranjang: " + sudahDiKeranjang + ")");
        }
        if (itemLama == null) {
            items.add(new ItemKeranjang(produk, jumlah));
        } else {
            itemLama.tambahJumlah(jumlah);
        }
    }

    public void hapus(int index) {
        items.remove(index);
    }

    public boolean isKosong() {
        return items.isEmpty();
    }

    public double getTotal() {
        double total = 0;
        for (ItemKeranjang item : items) {
            total += item.getTotal();
        }
        return total;
    }

    /** Mengurangi stok semua produk, membuat struk, lalu mengosongkan keranjang. */
    public String checkout() {
        if (isKosong()) {
            throw new IllegalStateException("Keranjang masih kosong");
        }
        StringBuilder struk = new StringBuilder("=== STRUK BELANJA ===\n");
        for (ItemKeranjang item : items) {
            item.getProduk().kurangiStok(item.getJumlah());
            struk.append(item.getProduk().getNama())
                 .append(" x").append(item.getJumlah())
                 .append("  ").append(Format.rupiah(item.getTotal()))
                 .append("\n");
        }
        struk.append("---------------------\n")
             .append("TOTAL: ").append(Format.rupiah(getTotal()));
        items.clear();
        return struk.toString();
    }

    private ItemKeranjang cari(Produk produk) {
        for (ItemKeranjang item : items) {
            if (item.getProduk() == produk) {
                return item;
            }
        }
        return null;
    }
}
