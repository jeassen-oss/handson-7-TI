// ===============================================================
// PROGRAM: Static vs Instance Practice
// Tujuan: Memahami perbedaan antara anggota static dan instance
// ===============================================================

public class StaticVsInstancePractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Static vs Instance
         * Fokus: bagaimana static dan instance bekerja dalam Java.
         */

        // ===== STATIC VARIABLES DEMO =====
        System.out.println("=== STATIC VARIABLES DEMO ===");

        // Membuat 3 objek Counter
        Counter c1 = new Counter("Counter 1");
        Counter c2 = new Counter("Counter 2");
        Counter c3 = new Counter("Counter 3");

        // Menampilkan info masing-masing objek
        c1.displayCounterInfo();
        c2.displayCounterInfo();
        c3.displayCounterInfo();

        // Menunjukkan bahwa globalCount (static variable)
        // di-share oleh semua objek Counter
        System.out.println("Total globalCount (shared): " + Counter.getGlobalCount());

        // ===== STATIC METHODS DEMO =====
        System.out.println("\n=== STATIC METHODS DEMO ===");

        // Memanggil static methods di MathUtils tanpa membuat object
        double area = MathUtils.calculateCircleArea(7);
        System.out.println("Luas lingkaran (r=7): " + area);

        boolean prime = MathUtils.isPrime(11);
        System.out.println("Apakah 11 bilangan prima? " + prime);

        int fact = MathUtils.factorial(5);
        System.out.println("Faktorial 5 = " + fact);

        double pow = MathUtils.power(2, 8);
        System.out.println("2 pangkat 8 = " + pow);

        // ===== STATIC VS INSTANCE COMPARISON =====
        System.out.println("\n=== STATIC VS INSTANCE COMPARISON ===");

        // Mengatur nama universitas (static)
        Student.setUniversityName("Universitas Teknologi Nusantara");

        // Membuat dua object Student (instance berbeda)
        Student s1 = new Student("S001", "Jesen", "Informatika", 3.8);
        Student s2 = new Student("S002", "Bima", "Sistem Informasi", 3.2);

        // Menampilkan data mahasiswa
        s1.displayStudentInfo();
        s2.displayStudentInfo();

        // Static variable totalStudents diakses via class
        System.out.println("Total mahasiswa: " + Student.getTotalStudents());

        // ===== STATIC INITIALIZATION =====
        System.out.println("\n=== STATIC INITIALIZATION ===");

        // Static block pada class DatabaseConnection akan otomatis dijalankan
        DatabaseConnection conn1 = DatabaseConnection.getConnection();
        DatabaseConnection conn2 = DatabaseConnection.getConnection();

        // Memanggil instance method dari object
        conn1.executeQuery("SELECT * FROM users");

        // Menutup salah satu koneksi
        conn2.disconnect();

        System.out.println("Koneksi aktif: " + DatabaseConnection.getActiveConnectionCount());

        // Menutup semua koneksi (static method)
        DatabaseConnection.closeAllConnections();

        // ===== BEST PRACTICES =====
        System.out.println("\n=== BEST PRACTICES ===");

        Counter.displayAppInfo(); // Static method yang menampilkan info global
        System.out.println("Gunakan static untuk data global dan utility, instance untuk data spesifik objek.");
    }
}

// ===============================================================
// CLASS: Counter
// Menunjukkan perbedaan static vs instance variables
// ===============================================================
class Counter {
    // Static variable → milik class, shared oleh semua objek
    private static int globalCount = 0;

    // Static constant → nilai tetap milik class
    static final String APP_NAME = "CounterApp v1.0";

    // Instance variable → milik setiap objek
    private int instanceCount;
    private String counterName;

    // Static initialization block
    // Dijalankan hanya sekali saat class di-load ke memori
    static {
        System.out.println("[Static Block] Counter class diinisialisasi...");
    }

    // Constructor → setiap kali objek baru dibuat
    public Counter(String name) {
        this.counterName = name;
        globalCount++;     // menambah counter global (shared)
        instanceCount++;   // menambah counter milik objek
    }

    // Static method untuk mendapatkan nilai globalCount
    public static int getGlobalCount() {
        return globalCount;
    }

    // Static method untuk mereset globalCount
    public static void resetGlobalCount() {
        globalCount = 0;
    }

    // Static method untuk menampilkan info aplikasi
    public static void displayAppInfo() {
        System.out.println("Aplikasi: " + APP_NAME);
    }

    // Instance method → butuh objek untuk dipanggil
    public int getInstanceCount() {
        return instanceCount;
    }

    public void incrementInstance() {
        instanceCount++;
    }

    public void displayCounterInfo() {
        System.out.println(counterName + " | instanceCount=" + instanceCount + " | globalCount=" + globalCount);
    }
}

// ===============================================================
// CLASS: MathUtils
// Menunjukkan penggunaan static methods untuk fungsi utility
// ===============================================================
class MathUtils {
    // Static constants (konstanta matematika)
    static final double PI = 3.14159;
    static final double E = 2.71828;

    // Private constructor → mencegah pembuatan object dari luar
    private MathUtils() {}

    // Static method → tidak butuh object
    public static double calculateCircleArea(double radius) {
        return PI * radius * radius;
    }

    // Static method lain: menghitung jarak antara dua titik
    public static double calculateDistance(double x1, double y1, double x2, double y2) {
        return Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
    }

    // Mengecek apakah angka merupakan bilangan prima
    public static boolean isPrime(int number) {
        if (number <= 1) return false;
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) return false;
        }
        return true;
    }

    // Menghitung faktorial
    public static int factorial(int n) {
        int result = 1;
        for (int i = 2; i <= n; i++) result *= i;
        return result;
    }

    // Pangkat (base^exponent)
    public static double power(double base, int exponent) {
        double result = 1;
        for (int i = 1; i <= exponent; i++) result *= base;
        return result;
    }
}

// ===============================================================
// CLASS: DatabaseConnection
// Menunjukkan static block dan penggunaan static untuk resource global
// ===============================================================
class DatabaseConnection {
    // Static variables (shared oleh semua koneksi)
    private static int maxConnections = 3;
    private static int activeConnections = 0;
    private static boolean isInitialized;

    // Instance variables (spesifik per koneksi)
    private String connectionId;
    private boolean isConnected;
    private String database = "MainDB";

    // Static initialization block → hanya dijalankan sekali
    static {
        System.out.println("[Static Block] Database connection pool diinisialisasi...");
        isInitialized = true;
    }

    // Private constructor → hanya bisa dipanggil lewat static method getConnection()
    private DatabaseConnection(String id) {
        this.connectionId = id;
        this.isConnected = true;
        activeConnections++;
    }

    // Static method: membuat koneksi baru
    public static DatabaseConnection getConnection() {
        if (activeConnections < maxConnections) {
            return new DatabaseConnection("CONN-" + (activeConnections + 1));
        } else {
            System.out.println("❌ Tidak bisa membuat koneksi baru (maksimum tercapai)");
            return null;
        }
    }

    // Static method: menutup semua koneksi aktif
    public static void closeAllConnections() {
        System.out.println("Semua koneksi ditutup.");
        activeConnections = 0;
    }

    // Static method: melihat jumlah koneksi aktif
    public static int getActiveConnectionCount() {
        return activeConnections;
    }

    // Instance method: menghubungkan koneksi
    public void connect() {
        if (!isConnected) {
            isConnected = true;
            activeConnections++;
            System.out.println(connectionId + " terkoneksi ke database.");
        }
    }

    // Instance method: memutus koneksi
    public void disconnect() {
        if (isConnected) {
            isConnected = false;
            activeConnections--;
            System.out.println(connectionId + " terputus dari database.");
        }
    }

    // Instance method: menjalankan query
    public void executeQuery(String query) {
        if (isConnected) {
            System.out.println(connectionId + " menjalankan query: " + query);
        } else {
            System.out.println("❌ " + connectionId + " tidak terkoneksi.");
        }
    }
}

// ===============================================================
// CLASS: Student
// Menggabungkan static dan instance members
// ===============================================================
class Student {
    // Static variables → milik semua mahasiswa
    private static String universityName;
    private static int totalStudents = 0;

    // Instance variables → milik tiap mahasiswa
    private String studentId, name, major;
    private double gpa;

    // Constructor → menambah jumlah mahasiswa setiap kali object dibuat
    public Student(String id, String name, String major, double gpa) {
        this.studentId = id;
        this.name = name;
        this.major = major;
        this.gpa = gpa;
        totalStudents++;
    }

    // Static methods → bekerja pada level class, bukan objek
    public static int getTotalStudents() {
        return totalStudents;
    }

    public static void setUniversityName(String name) {
        universityName = name;
    }

    public static String getUniversityName() {
        return universityName;
    }

    // Instance methods → bekerja pada level objek
    public void updateGPA(double newGPA) {
        this.gpa = newGPA;
    }

    public void displayStudentInfo() {
        System.out.println("[" + universityName + "] " + name + " (" + studentId + ") - " + major + ", GPA: " + gpa);
    }

    // Mengecek apakah mahasiswa termasuk “honor student”
    public boolean isHonorStudent() {
        return gpa >= 3.75;
    }
}
