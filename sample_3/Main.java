package sample_3;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

/**
 * Aplikasi Toko Online sederhana (GUI Java Swing).
 * Kiri: daftar produk. Kanan: keranjang belanja.
 */
public class Main {

    private final JFrame frame = new JFrame("Toko Online Sederhana");

    // POLYMORPHISM: satu list bertipe Produk berisi ProdukFisik dan ProdukDigital
    private final List<Produk> katalog = new ArrayList<>();
    private final Keranjang keranjang = new Keranjang();

    private final DefaultTableModel modelProduk = tabelModel("Kode", "Nama", "Kategori", "Harga", "Stok");
    private final DefaultTableModel modelKeranjang = tabelModel("Nama", "Jumlah", "Subtotal", "Ongkir/Biaya", "Total");
    private final JTable tabelProduk = new JTable(modelProduk);
    private final JTable tabelKeranjang = new JTable(modelKeranjang);
    private final JSpinner inputJumlah = new JSpinner(new SpinnerNumberModel(1, 1, 99, 1));
    private final JLabel labelTotal = new JLabel();

    public Main() {
        isiKatalog();
        susunTampilan();
        refreshTabelProduk();
        refreshKeranjang();
    }

    private void isiKatalog() {
        katalog.add(new ProdukFisik("P01", "Kaos Polos", 75_000, 10, 0.3));
        katalog.add(new ProdukFisik("P02", "Sepatu Sneakers", 350_000, 5, 1.2));
        katalog.add(new ProdukFisik("P03", "Tas Ransel", 200_000, 3, 0.8));
        katalog.add(new ProdukDigital("D01", "E-Book Java OOP", 50_000, 100));
        katalog.add(new ProdukDigital("D02", "Voucher Game 100K", 98_000, 20));
    }

    private void susunTampilan() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(10, 10));

        JLabel judul = new JLabel("Toko Online Sederhana", JLabel.CENTER);
        judul.setFont(judul.getFont().deriveFont(Font.BOLD, 20f));
        judul.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        frame.add(judul, BorderLayout.NORTH);

        // ---- Panel kiri: daftar produk ----
        tabelProduk.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JButton tombolTambah = new JButton("Tambah ke Keranjang");
        tombolTambah.addActionListener(e -> tambahKeKeranjang());

        JPanel aksiProduk = new JPanel(new FlowLayout(FlowLayout.LEFT));
        aksiProduk.add(new JLabel("Jumlah:"));
        aksiProduk.add(inputJumlah);
        aksiProduk.add(tombolTambah);

        JPanel panelProduk = new JPanel(new BorderLayout());
        panelProduk.setBorder(BorderFactory.createTitledBorder("Daftar Produk"));
        panelProduk.add(new JScrollPane(tabelProduk), BorderLayout.CENTER);
        panelProduk.add(aksiProduk, BorderLayout.SOUTH);

        // ---- Panel kanan: keranjang ----
        tabelKeranjang.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JButton tombolHapus = new JButton("Hapus Item");
        tombolHapus.addActionListener(e -> hapusDariKeranjang());
        JButton tombolCheckout = new JButton("Checkout");
        tombolCheckout.addActionListener(e -> checkout());
        labelTotal.setFont(labelTotal.getFont().deriveFont(Font.BOLD, 16f));

        JPanel aksiKeranjang = new JPanel(new FlowLayout(FlowLayout.LEFT));
        aksiKeranjang.add(labelTotal);
        aksiKeranjang.add(tombolHapus);
        aksiKeranjang.add(tombolCheckout);

        JPanel panelKeranjang = new JPanel(new BorderLayout());
        panelKeranjang.setBorder(BorderFactory.createTitledBorder("Keranjang Belanja"));
        panelKeranjang.add(new JScrollPane(tabelKeranjang), BorderLayout.CENTER);
        panelKeranjang.add(aksiKeranjang, BorderLayout.SOUTH);

        JPanel isi = new JPanel(new GridLayout(1, 2, 10, 0));
        isi.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        isi.add(panelProduk);
        isi.add(panelKeranjang);
        frame.add(isi, BorderLayout.CENTER);

        frame.setSize(1000, 450);
        frame.setLocationRelativeTo(null);
    }

    // ================== Aksi tombol ==================

    private void tambahKeKeranjang() {
        int baris = tabelProduk.getSelectedRow();
        if (baris < 0) {
            pesanError("Pilih produk terlebih dahulu.");
            return;
        }
        Produk produk = katalog.get(baris);
        int jumlah = (Integer) inputJumlah.getValue();
        try {
            keranjang.tambah(produk, jumlah);
            refreshKeranjang();
        } catch (IllegalArgumentException ex) {
            pesanError(ex.getMessage());
        }
    }

    private void hapusDariKeranjang() {
        int baris = tabelKeranjang.getSelectedRow();
        if (baris < 0) {
            pesanError("Pilih item di keranjang yang ingin dihapus.");
            return;
        }
        keranjang.hapus(baris);
        refreshKeranjang();
    }

    private void checkout() {
        if (keranjang.isKosong()) {
            pesanError("Keranjang masih kosong.");
            return;
        }
        int konfirmasi = JOptionPane.showConfirmDialog(frame,
                "Total belanja " + Format.rupiah(keranjang.getTotal()) + ". Lanjut bayar?",
                "Checkout", JOptionPane.YES_NO_OPTION);
        if (konfirmasi != JOptionPane.YES_OPTION) {
            return;
        }
        String struk = keranjang.checkout();
        JOptionPane.showMessageDialog(frame, struk, "Pembayaran Berhasil", JOptionPane.INFORMATION_MESSAGE);
        refreshTabelProduk(); // stok berkurang
        refreshKeranjang();
    }

    // ================== Update tampilan ==================

    private void refreshTabelProduk() {
        modelProduk.setRowCount(0);
        for (Produk p : katalog) {
            modelProduk.addRow(new Object[] {
                p.getKode(), p.getNama(), p.getKategori(), Format.rupiah(p.getHarga()), p.getStok()
            });
        }
    }

    private void refreshKeranjang() {
        modelKeranjang.setRowCount(0);
        for (ItemKeranjang item : keranjang.getItems()) {
            modelKeranjang.addRow(new Object[] {
                item.getProduk().getNama(),
                item.getJumlah(),
                Format.rupiah(item.getSubtotal()),
                Format.rupiah(item.getBiayaTambahan()),
                Format.rupiah(item.getTotal())
            });
        }
        labelTotal.setText("Total: " + Format.rupiah(keranjang.getTotal()));
    }

    private void pesanError(String pesan) {
        JOptionPane.showMessageDialog(frame, pesan, "Peringatan", JOptionPane.WARNING_MESSAGE);
    }

    /** Model tabel yang tidak bisa diedit langsung oleh user. */
    private static DefaultTableModel tabelModel(String... kolom) {
        return new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    public void tampilkan() {
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().tampilkan());
    }
}
