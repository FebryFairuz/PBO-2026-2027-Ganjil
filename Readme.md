# Sample 1

Program Java sederhana yang mencetak teks `hello`.

## Isi Program

`Main.java`:

```java
public class Main {
    public static void main(String[] args) {
        System.out.println("hello");
    }
}
```

## Prasyarat

- Java Development Kit (JDK) sudah terpasang. Cek dengan:

  ```bash
  java -version
  javac -version
  ```

## Cara Menjalankan

Setiap sample sekarang memakai `package` (lihat bagian [Package per folder](#package-per-folder)), jadi perintah dijalankan dari **root project**, bukan dari dalam folder sample.

1. Buka terminal di root project:

   ```bash
   cd /Users/febryfairuz/Documents/IBIK/2026-2027/PBO/study-cases
   ```

2. Compile semua file `.java` di folder sample menjadi bytecode `.class`:

   ```bash
   javac -d class sample_1/*.java
   ```

3. Jalankan program dengan nama lengkap class (`package.Class`):

   ```bash
   java -cp class sample_1.Main
   ```

Atau cukup: `./run.sh sample_1`.

## Hasil

Setelah dijalankan, output yang muncul:

```
hello
```

## Kenapa muncul file `.class`?

`javac` adalah **Java Compiler** (kompiler Java). Tugasnya menerjemahkan kode sumber yang kamu tulis (file `.java`) menjadi **bytecode** (file `.class`).

Prosesnya:

```
Main.java  ──(javac / kompilasi)──►  Main.class  ──(java / dijalankan)──►  output "hello"
   kode sumber                       bytecode                            hasil di terminal
   (bisa dibaca manusia)             (dibaca mesin)
```

### Isi file `.class`

File `.class` berisi **bytecode**, yaitu instruksi level rendah dalam format khusus yang dimengerti oleh **Java Virtual Machine (JVM)** — bukan kode mesin untuk CPU tertentu, dan bukan lagi teks yang mudah dibaca manusia.

Contoh: baris `System.out.println("hello")` di `Main.java`, setelah dikompilasi menjadi sekumpulan instruksi bytecode seperti `getstatic`, `ldc`, `invokevirtual`, `return`, dst.

### Kenapa harus lewat tahap ini dulu?

1. **Java itu bahasa yang dikompilasi + diinterpretasi (hybrid).** Jadi ada dua tahap:
   - **Kompilasi** (`javac`): mengubah `.java` → `.class`.
   - **Eksekusi** (`java`): JVM membaca dan menjalankan `.class`.
2. **JVM tidak membaca `.java` langsung.** Yang dijalankan oleh perintah `java Main` adalah bytecode di `Main.class`, bukan file teks `Main.java`.
3. **Portabilitas (write once, run anywhere).** Karena `.class` berisi bytecode yang bersifat universal, file `.class` yang sama bisa dijalankan di JVM di sistem operasi mana pun (Windows, macOS, Linux) tanpa perlu dikompilasi ulang.

### Singkatnya

- `javac` = **compiler**, tugasnya mengubah kode sumber menjadi bytecode.
- `.class` = **hasil kompilasi** (bytecode) yang siap dijalankan JVM.
- `.java` = kode sumber yang kamu tulis dan baca.
- `.class` muncul secara otomatis setiap kali kamu menjalankan `javac`, dan selalu diperlukan agar program bisa dijalankan dengan `java`.

Untuk melihat isi bytecode, gunakan perintah:

```bash
javap -c Main
```

## Catatan penting

- Nama file harus sama persis dengan nama class: `public class Main` → file bernama `Main.java`. ✅ (sudah sesuai)
- Deklarasi `package` harus sama dengan path folder: file di `sample_1/` memakai `package sample_1;`.
- Langkah compile (`javac`) wajib dilakukan **sebelum** `java`, karena Java butuh file bytecode (`Main.class`).
- Setelah di-compile, akan muncul file `class/sample_1/Main.class`. File itu yang dijalankan oleh `java -cp class sample_1.Main` (tanpa ekstensi `.class`).
- Untuk menjalankan lagi setelah ada perubahan kode, compile ulang dulu (atau pakai `./run.sh`, yang selalu compile ulang).

## Package per folder

Semua sample berada di satu workspace. Kalau file-filenya tidak memakai `package` (*default package*), VS Code menganggap semuanya satu project. Akibatnya class dengan nama sama, misalnya dua `Mobil` dan dua `Main`, saling bentrok. VS Code lalu menampilkan error seperti `The constructor Mobil(String, int, String) is undefined`, padahal kodenya benar.

Solusinya, setiap folder diberi `package` sendiri:

| Folder | Package | Class utama |
|---|---|---|
| `sample_1/` | `sample_1` | `sample_1.Main` |
| `sample_principal_oop/` | `sample_principal_oop` | `sample_principal_oop.Main` |
| `sample_3/` | `sample_3` | `sample_3.Main` (GUI Swing) |
| `sample_principal_oop/encapsulation/` | `sample_principal_oop.encapsulation` | — (berisi `Kendaraan`, `Mobil`) |
| `sample_principal_oop/inheritance/` | `sample_principal_oop.inheritance` | — (berisi `Pegawai`, `Manajer`, `Programmer`) |
| `sample_principal_oop/abstraction/` | `sample_principal_oop.abstraction` | — (berisi `BangunDatar`, `Persegi`, `Lingkaran`) |
| `sample_principal_oop/polymorphism/` | `sample_principal_oop.polymorphism` | — (berisi `Hewan`, `Kucing`, `Anjing`, `Burung`, `Kalkulator`) |

`sample_principal_oop/Main.java` berada di package yang berbeda dari `Mobil`, jadi perlu `import`:

```java
package sample_principal_oop;

import sample_principal_oop.encapsulation.Mobil;
```

Agar bisa di-`import` dari package lain, class dan method yang dipakai harus `public`.

Nama folder memakai `_`, bukan `-`, karena tanda `-` tidak boleh dipakai di nama package Java.

## Contoh 4 pilar OOP (`sample_principal_oop`)

[`sample_principal_oop/Main.java`](sample_principal_oop/Main.java) memanggil keempat contoh secara berurutan. Jalankan dengan `./run.sh sample_principal_oop`.

| Pilar | Contoh | Konsep yang ditunjukkan |
|---|---|---|
| Encapsulation | `Kendaraan`, `Mobil` | Atribut `private`, diakses lewat getter/setter |
| Inheritance | `Pegawai` → `Manajer`, `Programmer` | `extends`, `super(...)`, method warisan, method tambahan, override yang memanggil `super.tampilkanInfo()` |
| Abstraction | `BangunDatar` (abstract) → `Persegi`, `Lingkaran` | Class & method `abstract`: induk menentukan *apa* (`hitungLuas()`), subclass menentukan *bagaimana* |
| Polymorphism | `Hewan` → `Kucing`, `Anjing`, `Burung`; `Kalkulator` | **Overriding** (runtime): `Hewan[]` berisi objek berbeda, `suara()` hasilnya berbeda. **Overloading** (compile-time): `tambah(...)` dengan parameter berbeda |

## Sample 3: Toko Online (GUI Java Swing)

Aplikasi toko online sederhana. Pilih produk di tabel kiri, tentukan jumlah, klik **Tambah ke Keranjang**, lalu **Checkout** untuk melihat struk. Stok produk otomatis berkurang setelah checkout.

```bash
./run.sh sample_3
```

| Class | Pilar OOP |
|---|---|
| `Produk` (abstract) | **Abstraction**: method `getKategori()` dan `hitungBiayaTambahan()` tanpa isi. **Encapsulation**: atribut `private`, stok hanya bisa dikurangi lewat `kurangiStok()` yang divalidasi |
| `ProdukFisik`, `ProdukDigital` | **Inheritance**: `extends Produk`. **Polymorphism**: biaya tambahan berbeda (ongkir Rp10.000/kg vs biaya layanan Rp2.000/item) |
| `ItemKeranjang` | **Polymorphism**: memanggil `produk.hitungBiayaTambahan()` tanpa perlu tahu jenis produknya |
| `Keranjang` | **Encapsulation**: list item `private`, `getItems()` read-only, validasi stok saat `tambah()` |
| `Main` | Tampilan Swing (`JFrame`, `JTable`, `JSpinner`, `JButton`, `JOptionPane`) |

## Memisahkan file `.class` ke folder `class/`

Secara default, `javac` menaruh `.class` **di sebelah** file `.java`-nya, sehingga folder kode jadi bercampur dengan hasil kompilasi. Dengan opsi `-d class`, semua `.class` dikumpulkan di folder `class/` di root project. Subfoldernya otomatis mengikuti nama package:

```
class/
├── sample_1/
│   ├── Kendaraan.class
│   ├── Main.class
│   ├── Mobil.class
│   └── Motor.class
└── sample_principal_oop/
    ├── Main.class
    └── encapsulation/
        ├── Kendaraan.class
        └── Mobil.class
```

### Kuncinya ada di opsi `-d` dan `-cp`

Jalankan dari root project:

```bash
javac -d class sample_1/*.java
java -cp class sample_1.Main

javac -d class sample_principal_oop/*.java sample_principal_oop/encapsulation/*.java
java -cp class sample_principal_oop.Main
```

- `-d class` → simpan `.class` ke folder `class/` sesuai struktur package (folder dibuat otomatis kalau belum ada).
- `-cp class` → beri tahu `java` di mana mencari `.class` (`cp` = *classpath*).
- `sample_1.Main` → nama lengkap class, yaitu `package.NamaClass`.
- `sample_1/*.java` → compile semua file `.java` di folder itu sekaligus. Ini penting karena `Main` membutuhkan `Kendaraan`, `Mobil`, dan `Motor`.
- Untuk `sample_principal_oop`, file di subfolder `encapsulation/` juga harus ikut di-compile, karena `Main` meng-`import` `Mobil` dari sana.

### Cara singkat: `run.sh`

Supaya tidak perlu mengetik perintah panjang, gunakan script `run.sh` di root project. Script ini meng-compile semua `.java` di folder sample (termasuk subfoldernya) ke `class/`, lalu langsung menjalankan `Main` di package tersebut:

```bash
./run.sh sample_1
./run.sh sample_principal_oop           # bisa nama folder
./run.sh sample_principal_oop/Main.java # atau path file
```

### Membersihkan hasil kompilasi

Karena semua `.class` ada di satu tempat, cukup hapus folder `class/`:

```bash
rm -rf class
```

File `.class` akan dibuat ulang setiap kali kamu meng-compile lagi.
