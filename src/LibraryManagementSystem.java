import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;

/**
 * PROGRAM: Library Management System
 * Tujuan: Demonstrasi lengkap konsep OOP (Encapsulation, Static, Class, Object, Enum, Utility Class)
 * Penulis: Jesen
 *
 * Fitur utama:
 * - Manajemen buku
 * - Registrasi anggota
 * - Peminjaman & pengembalian buku
 * - Perhitungan denda otomatis
 * - Laporan sederhana (popularitas buku & status anggota)
 */

public class LibraryManagementSystem {
    public static void main(String[] args) {
        System.out.println("=== LIBRARY MANAGEMENT SYSTEM ===\n");

        // Membuat instance Library
        Library library = new Library("Perpustakaan Teknologi");

        // ====== Tambah Buku ======
        System.out.println("=== ADD BOOKS ===");
        library.addBook(new Book("978-1111111111", "Java Programming", "James Gosling", "TechBooks", 2015, BookCategory.SCIENCE));
        library.addBook(new Book("978-2222222222", "Clean Code", "Robert C. Martin", "Prentice Hall", 2008, BookCategory.NON_FICTION));
        library.addBook(new Book("978-3333333333", "Harry Potter", "J.K. Rowling", "Bloomsbury", 1997, BookCategory.FICTION));

        // ====== Registrasi Member ======
        System.out.println("\n=== REGISTER MEMBERS ===");
        Member m1 = new Member("Alice", "alice@gmail.com", "08123456789", "Jakarta", MembershipType.STUDENT);
        Member m2 = new Member("Bob", "bob@gmail.com", "08234567890", "Bandung", MembershipType.PUBLIC);
        library.registerMember(m1);
        library.registerMember(m2);

        // ====== Peminjaman Buku ======
        System.out.println("\n=== BORROW BOOK ===");
        library.borrowBook(m1.getMemberId(), "978-1111111111"); // Alice pinjam Java Programming
        library.borrowBook(m2.getMemberId(), "978-3333333333"); // Bob pinjam Harry Potter

        // ====== Pengembalian Buku ======
        System.out.println("\n=== RETURN BOOK ===");
        library.returnBook(m1.getMemberId(), "978-1111111111");

        // ====== Laporan ======
        System.out.println("\n=== REPORT ===");
        library.generatePopularBooksReport();
        library.generateActiveMembersReport();
        library.displayLibraryStats();
    }
}

/**
 * CLASS BOOK — Mewakili objek buku di perpustakaan
 * Menerapkan encapsulation (semua variabel private + getter/setter)
 */
class Book {
    // Variabel privat (data hanya bisa diakses lewat getter/setter)
    private String isbn;
    private String title;
    private String author;
    private String publisher;
    private int yearPublished;
    private BookCategory category;
    private boolean isAvailable;
    private int borrowCount;

    // Variabel static (berlaku untuk seluruh buku)
    private static int totalBooks = 0;

    // Constructor dengan parameter lengkap
    public Book(String isbn, String title, String author, String publisher, int year, BookCategory category) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.yearPublished = year;
        this.category = category;
        this.isAvailable = true;
        this.borrowCount = 0;
        totalBooks++; // setiap kali buku dibuat, jumlah total bertambah
    }

    // Getter & Setter dengan validasi
    public String getIsbn() { return isbn; }

    public String getTitle() { return title; }

    public boolean isAvailable() { return isAvailable; }

    public int getBorrowCount() { return borrowCount; }

    // Method bisnis: pinjam buku
    public boolean borrowBook() {
        if (isAvailable) {
            isAvailable = false;
            borrowCount++;
            return true;
        }
        return false;
    }

    // Method bisnis: kembalikan buku
    public void returnBook() {
        isAvailable = true;
    }

    // Method utilitas: tampilkan info buku
    public void displayBookInfo() {
        System.out.println("- " + title + " | " + author + " | Tahun: " + yearPublished + " | Tersedia: " + isAvailable);
    }

    // Dapatkan usia buku
    public int getAgeInYears() {
        return LocalDate.now().getYear() - yearPublished;
    }

    // Buku dianggap klasik jika berumur lebih dari 20 tahun
    public boolean isClassic() {
        return getAgeInYears() > 20;
    }

    // Total semua buku
    public static int getTotalBooks() { return totalBooks; }
}

/**
 * CLASS MEMBER — Mewakili anggota perpustakaan
 */
class Member {
    private String memberId;
    private String name;
    private String email;
    private String phone;
    private String address;
    private LocalDate joinDate;
    private MembershipType membershipType;
    private boolean isActive;

    // Variabel static (berlaku global)
    private static int totalMembers = 0;
    private static final int MAX_BOOKS_ALLOWED = 3; // batas pinjaman

    // Constructor
    public Member(String name, String email, String phone, String address, MembershipType type) {
        this.memberId = "MBR-" + UUID.randomUUID().toString().substring(0, 5).toUpperCase();
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.joinDate = LocalDate.now();
        this.membershipType = type;
        this.isActive = true;
        totalMembers++;
        System.out.println("Member terdaftar: " + name + " (" + memberId + ")");
    }

    // Getter
    public String getMemberId() { return memberId; }
    public String getName() { return name; }
    public boolean isActive() { return isActive; }

    // Hitung lama menjadi anggota
    public long calculateMembershipDuration() {
        return ChronoUnit.DAYS.between(joinDate, LocalDate.now());
    }

    // Naikkan level keanggotaan
    public void upgradeMembership(MembershipType newType) {
        this.membershipType = newType;
    }

    public static int getTotalMembers() { return totalMembers; }
}

/**
 * CLASS BORROW RECORD — Mencatat data peminjaman dan pengembalian buku
 */
class BorrowRecord {
    private String recordId;
    private String memberId;
    private String isbn;
    private LocalDate borrowDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private double fine;

    private static int totalRecords = 0;

    public BorrowRecord(String memberId, String isbn) {
        this.recordId = "REC-" + UUID.randomUUID().toString().substring(0, 5).toUpperCase();
        this.memberId = memberId;
        this.isbn = isbn;
        this.borrowDate = LocalDate.now();
        this.dueDate = borrowDate.plusDays(7); // batas 7 hari
        this.fine = 0;
        totalRecords++;
    }

    // Kembalikan buku dan hitung denda otomatis
    public void returnBook() {
        this.returnDate = LocalDate.now();
        if (isOverdue()) {
            this.fine = LibraryUtils.calculateLateFee(dueDate, returnDate);
        }
    }

    // Cek apakah terlambat
    public boolean isOverdue() {
        return LocalDate.now().isAfter(dueDate);
    }

    public double getFine() { return fine; }
    public String getIsbn() { return isbn; }
    public String getMemberId() { return memberId; }
}

/**
 * CLASS LIBRARY — Pusat logika bisnis utama
 */
class Library {
    private ArrayList<Book> books;
    private ArrayList<Member> members;
    private ArrayList<BorrowRecord> borrowRecords;

    private static String libraryName;
    private static final double FINE_PER_DAY = 2000.0;

    private int loanPeriodDays = 7;

    // Constructor
    public Library(String name) {
        libraryName = name;
        books = new ArrayList<>();
        members = new ArrayList<>();
        borrowRecords = new ArrayList<>();
        System.out.println("Library \"" + name + "\" berhasil dibuat.\n");
    }

    // Tambah buku baru
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Buku \"" + book.getTitle() + "\" berhasil ditambahkan.");
    }

    // Daftarkan anggota
    public void registerMember(Member member) {
        members.add(member);
    }

    // Pinjam buku
    public void borrowBook(String memberId, String isbn) {
        Member member = getMemberById(memberId);
        Book book = getBookByISBN(isbn);

        if (member != null && book != null && book.isAvailable()) {
            book.borrowBook();
            borrowRecords.add(new BorrowRecord(memberId, isbn));
            System.out.println(member.getName() + " meminjam \"" + book.getTitle() + "\".");
        } else {
            System.out.println("Gagal meminjam buku (tidak ditemukan atau sudah dipinjam).");
        }
    }

    // Kembalikan buku
    public void returnBook(String memberId, String isbn) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getMemberId().equals(memberId) && record.getIsbn().equals(isbn)) {
                record.returnBook();
                Book book = getBookByISBN(isbn);
                if (book != null) book.returnBook();
                System.out.println("Buku \"" + book.getTitle() + "\" dikembalikan. Denda: Rp" + record.getFine());
                return;
            }
        }
        System.out.println("Data peminjaman tidak ditemukan.");
    }

    // ===== Laporan =====
    public void generatePopularBooksReport() {
        System.out.println(">> Buku Terpopuler:");
        books.stream()
                .sorted(Comparator.comparingInt(Book::getBorrowCount).reversed())
                .limit(3)
                .forEach(b -> System.out.println(b.getTitle() + " (Dipinjam: " + b.getBorrowCount() + "x)"));
    }

    public void generateActiveMembersReport() {
        System.out.println("\n>> Member Aktif:");
        for (Member m : members) {
            if (m.isActive())
                System.out.println("- " + m.getName() + " (" + m.getMemberId() + ")");
        }
    }

    public void displayLibraryStats() {
        System.out.println("\n>> Statistik Perpustakaan:");
        System.out.println("Nama Perpustakaan: " + libraryName);
        System.out.println("Total Buku: " + Book.getTotalBooks());
        System.out.println("Total Member: " + Member.getTotalMembers());
    }

    // Helper methods untuk mencari data
    private Member getMemberById(String id) {
        for (Member m : members)
            if (m.getMemberId().equals(id))
                return m;
        return null;
    }

    private Book getBookByISBN(String isbn) {
        for (Book b : books)
            if (b.getIsbn().equals(isbn))
                return b;
        return null;
    }
}

/**
 * CLASS UTILITY STATIC — berisi fungsi umum (tidak butuh objek)
 */
class LibraryUtils {
    public static final double DAILY_FINE = 2000.0;

    // Validasi format ISBN (sederhana)
    public static boolean isValidISBN(String isbn) {
        return isbn != null && isbn.matches("\\d{3}-\\d{10}");
    }

    // Hitung denda berdasarkan tanggal jatuh tempo
    public static double calculateLateFee(LocalDate due, LocalDate returned) {
        long daysLate = ChronoUnit.DAYS.between(due, returned);
        return (daysLate > 0) ? daysLate * DAILY_FINE : 0;
    }

    // Format tanggal
    public static String formatDate(LocalDate date) {
        return date.format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
    }

    // Private constructor agar tidak bisa diinstansiasi
    private LibraryUtils() { }
}

/**
 * ENUM CATEGORY — daftar kategori buku
 */
enum BookCategory {
    FICTION, NON_FICTION, SCIENCE, HISTORY, BIOGRAPHY
}

/**
 * ENUM MEMBERSHIP TYPE — jenis keanggotaan
 */
enum MembershipType {
    STUDENT, FACULTY, PUBLIC
}
