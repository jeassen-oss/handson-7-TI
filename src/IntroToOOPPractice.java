import java.util.ArrayList;

public class IntroToOOPPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Introduction to OOP
         *
         * Tujuan:
         * Memahami perbedaan antara pemrograman prosedural dan object-oriented.
         */

        // ===== SEBELUM OOP: CARA PROSEDURAL =====
        System.out.println("=== SEBELUM OOP: CARA PROSEDURAL ===");

        // Data mahasiswa dengan cara lama (variabel terpisah)
        String namaMhs1 = "Andi";
        String nimMhs1 = "2310001";
        String jurusanMhs1 = "Informatika";
        double ipkMhs1 = 3.5;

        String namaMhs2 = "Budi";
        String nimMhs2 = "2310002";
        String jurusanMhs2 = "Sistem Informasi";
        double ipkMhs2 = 2.6;

        String namaMhs3 = "Citra";
        String nimMhs3 = "2310003";
        String jurusanMhs3 = "Teknik Komputer";
        double ipkMhs3 = 3.8;

        // Print data mahasiswa satu per satu (prosedural)
        System.out.println("Nama: " + namaMhs1 + ", NIM: " + nimMhs1 + ", Jurusan: " + jurusanMhs1 + ", IPK: " + ipkMhs1);
        System.out.println("Nama: " + namaMhs2 + ", NIM: " + nimMhs2 + ", Jurusan: " + jurusanMhs2 + ", IPK: " + ipkMhs2);
        System.out.println("Nama: " + namaMhs3 + ", NIM: " + nimMhs3 + ", Jurusan: " + jurusanMhs3 + ", IPK: " + ipkMhs3);

        System.out.println("\n=== MASALAH DENGAN CARA PROSEDURAL ===");
        /*
         * 1. Redundansi kode: Banyak variabel berulang (sulit menambah mahasiswa baru)
         * 2. Tidak terorganisir: Data mahasiswa tidak dikelompokkan dalam satu kesatuan
         * 3. Sulit dikelola: Jika ingin menambahkan fitur (misalnya cek kelulusan), semua harus diulang
         */

        // ===== DENGAN OOP: CARA OBJECT-ORIENTED =====
        System.out.println("\n=== DENGAN OOP: CARA OBJECT-ORIENTED ===");

        // Buat object Mahasiswa
        Mahasiswa m1 = new Mahasiswa("Andi", "2310001", "Informatika", 3.5);
        Mahasiswa m2 = new Mahasiswa("Budi", "2310002", "Sistem Informasi", 2.6);
        Mahasiswa m3 = new Mahasiswa("Citra", "2310003", "Teknik Komputer", 3.8);

        // Print data menggunakan method di class
        m1.tampilkanInfo();
        m2.tampilkanInfo();
        m3.tampilkanInfo();

        // ===== ANALOGI DUNIA NYATA =====
        System.out.println("\n=== ANALOGI DUNIA NYATA: PERPUSTAKAAN ===");

        // Buat beberapa object Buku
        Buku b1 = new Buku("Pemrograman Java", "Bapak Santoso", "ISBN001", 2020);
        Buku b2 = new Buku("Dasar-Dasar Database", "Ibu Rina", "ISBN002", 2019);
        Buku b3 = new Buku("Struktur Data", "Pak Joko", "ISBN003", 2021);

        // Buat perpustakaan dan tambahkan buku
        Perpustakaan perpustakaan = new Perpustakaan();
        perpustakaan.tambahBuku(b1);
        perpustakaan.tambahBuku(b2);
        perpustakaan.tambahBuku(b3);

        // Mahasiswa meminjam buku
        perpustakaan.pinjamBuku(m1, b2);
        perpustakaan.pinjamBuku(m2, b3);

        // Tampilkan status buku
        perpustakaan.tampilkanDaftarBuku();

        // Mahasiswa mengembalikan buku
        perpustakaan.kembalikanBuku(m1, b2);

        // Tampilkan status buku setelah pengembalian
        perpustakaan.tampilkanDaftarBuku();

        System.out.println("\n=== KEUNTUNGAN OOP ===");
        /*
         * 1. Reusability (kode bisa digunakan ulang lewat class)
         * 2. Mudah dikembangkan (tinggal tambah class baru)
         * 3. Lebih terorganisir (data dan fungsi dalam satu objek)
         * 4. Pemeliharaan lebih mudah
         * 5. Dapat memodelkan dunia nyata dengan lebih baik
         */
    }
}

// ===== CLASS MAHASISWA =====
class Mahasiswa {
    String nama;
    String nim;
    String jurusan;
    double ipk;

    // Constructor
    public Mahasiswa(String nama, String nim, String jurusan, double ipk) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        this.ipk = ipk;
    }

    // Method tampilkan info
    public void tampilkanInfo() {
        System.out.println("Nama: " + nama + " | NIM: " + nim + " | Jurusan: " + jurusan + " | IPK: " + ipk +
                " | Lulus: " + (isLulus() ? "Ya" : "Tidak") +
                " | Predikat: " + getPredikat());
    }

    // Method cek kelulusan
    public boolean isLulus() {
        return ipk >= 2.75;
    }

    // Method hitung predikat
    public String getPredikat() {
        if (ipk >= 3.75) return "Cumlaude";
        else if (ipk >= 3.0) return "Sangat Baik";
        else if (ipk >= 2.75) return "Baik";
        else return "Perlu Perbaikan";
    }
}

// ===== CLASS BUKU =====
class Buku {
    String judul;
    String penulis;
    String isbn;
    int tahunTerbit;
    boolean tersedia;

    public Buku(String judul, String penulis, String isbn, int tahunTerbit) {
        this.judul = judul;
        this.penulis = penulis;
        this.isbn = isbn;
        this.tahunTerbit = tahunTerbit;
        this.tersedia = true;
    }

    public void tampilkanInfo() {
        System.out.println(judul + " oleh " + penulis + " (" + tahunTerbit + ") - " +
                (tersedia ? "Tersedia" : "Dipinjam"));
    }

    public void pinjam() {
        if (tersedia) {
            tersedia = false;
            System.out.println("Buku \"" + judul + "\" berhasil dipinjam.");
        } else {
            System.out.println("Buku \"" + judul + "\" sedang dipinjam orang lain.");
        }
    }

    public void kembalikan() {
        tersedia = true;
        System.out.println("Buku \"" + judul + "\" telah dikembalikan.");
    }
}

// ===== CLASS PERPUSTAKAAN =====
class Perpustakaan {
    ArrayList<Buku> daftarBuku = new ArrayList<>();

    public void tambahBuku(Buku buku) {
        daftarBuku.add(buku);
    }

    public void tampilkanDaftarBuku() {
        System.out.println("\nDaftar Buku di Perpustakaan:");
        for (Buku b : daftarBuku) {
            b.tampilkanInfo();
        }
    }

    public void pinjamBuku(Mahasiswa mhs, Buku buku) {
        System.out.println(mhs.nama + " mencoba meminjam buku \"" + buku.judul + "\"...");
        buku.pinjam();
    }

    public void kembalikanBuku(Mahasiswa mhs, Buku buku) {
        System.out.println(mhs.nama + " mengembalikan buku \"" + buku.judul + "\"...");
        buku.kembalikan();
    }
}
