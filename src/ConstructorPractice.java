import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class ConstructorPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Constructors
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk menguasai
         * constructors, constructor overloading, dan keyword this.
         */

        // ===== DEFAULT VS CUSTOM CONSTRUCTOR =====
        System.out.println("=== DEFAULT VS CUSTOM CONSTRUCTOR ===");

        // Latihan 1: Memahami default constructor
        SimpleClass sc1 = new SimpleClass();
        sc1.message();

        // Demonstrasi custom constructor
        SimpleClass sc2 = new SimpleClass("Objek kedua dengan custom constructor");
        sc2.message();

        // ===== CONSTRUCTOR OVERLOADING =====
        System.out.println("\n=== CONSTRUCTOR OVERLOADING ===");

        Product p1 = new Product("P001", "Laptop", "Laptop gaming", 15000000, "Elektronik", 10, "ASUS");
        Product p2 = new Product("P002", "Mouse", 250000);
        Product p3 = new Product(p1); // Copy constructor
        Product p4 = new Product(); // Default constructor

        p1.displayProductInfo();
        p2.displayProductInfo();
        p3.displayProductInfo();
        p4.displayProductInfo();

        // ===== KEYWORD THIS =====
        System.out.println("\n=== KEYWORD THIS ===");

        p1.updateStock(5);
        p2.applyDiscount(10);
        System.out.println("Apakah " + p1.name + " tersedia? " + p1.isAvailable());

        // ===== CONSTRUCTOR CHAINING =====
        System.out.println("\n=== CONSTRUCTOR CHAINING ===");

        Employee e1 = new Employee();
        Employee e2 = new Employee("E002");
        Employee e3 = new Employee("E003", "Jesen", "Situmorang");
        Employee e4 = new Employee("E004", "Mira", "Putri", "IT", "Programmer", 8500000, LocalDate.of(2020, 5, 10));

        e4.getEmployeeInfo();
        e4.giveRaise(10);
        System.out.println("Masa kerja " + e4.getFullName() + ": " + e4.calculateYearsOfService() + " tahun");

        // ===== INITIALIZATION ORDER =====
        System.out.println("\n=== INITIALIZATION ORDER ===");
        InitializationDemo demo = new InitializationDemo();
    }
}

// ===== CLASS DEFINITIONS =====

// Implementasi class SimpleClass
class SimpleClass {
    String message;

    // Default constructor
    public SimpleClass() {
        this.message = "Objek dibuat dengan default constructor";
    }

    // Custom constructor
    public SimpleClass(String message) {
        this.message = message;
    }

    public void message() {
        System.out.println(message);
    }
}

// Implementasi class Product dengan constructor overloading
class Product {
    String productId;
    String name;
    String description;
    double price;
    String category;
    int inStock;
    String supplier;

    // Constructor 1: Full parameters
    public Product(String productId, String name, String description, double price, String category, int inStock, String supplier) {
        this.productId = productId;
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
        this.inStock = inStock;
        this.supplier = supplier;
    }

    // Constructor 2: Essential parameters only
    public Product(String productId, String name, double price) {
        this(productId, name, "Belum ada deskripsi", price, "Umum", 0, "Tidak diketahui");
    }

    // Constructor 3: Copy constructor
    public Product(Product other) {
        this(other.productId, other.name, other.description, other.price, other.category, other.inStock, other.supplier);
    }

    // Constructor 4: Default constructor
    public Product() {
        this("UNKNOWN", "Produk Default", "Tidak ada deskripsi", 0.0, "Umum", 0, "Tidak diketahui");
    }

    // Methods
    public void displayProductInfo() {
        System.out.println("[" + productId + "] " + name + " - Rp" + price + " (" + category + ")");
    }

    public void updateStock(int quantity) {
        this.inStock += quantity;
        System.out.println("Stok " + this.name + " bertambah " + quantity + " → total: " + this.inStock);
    }

    public void applyDiscount(double percentage) {
        this.price -= this.price * (percentage / 100);
        System.out.println("Diskon " + percentage + "% diterapkan ke " + this.name + ". Harga baru: Rp" + this.price);
    }

    public boolean isAvailable() {
        return this.inStock > 0;
    }
}

// Implementasi class Employee dengan constructor chaining
class Employee {
    String employeeId;
    String firstName;
    String lastName;
    String department;
    String position;
    double salary;
    LocalDate hireDate;

    // Default constructor
    public Employee() {
        this("E001", "Anonim", "Tanpa Nama", "HRD", "Staff", 5000000, LocalDate.now());
    }

    // Constructor 2: ID saja
    public Employee(String employeeId) {
        this(employeeId, "Tidak diketahui", "Tidak diketahui", "General", "Karyawan", 5000000, LocalDate.now());
    }

    // Constructor 3: ID, nama depan & belakang
    public Employee(String employeeId, String firstName, String lastName) {
        this(employeeId, firstName, lastName, "General", "Karyawan", 5500000, LocalDate.now());
    }

    // Constructor lengkap
    public Employee(String employeeId, String firstName, String lastName, String department, String position, double salary, LocalDate hireDate) {
        this.employeeId = employeeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.department = department;
        this.position = position;
        this.salary = salary;
        this.hireDate = hireDate;
        System.out.println("Karyawan baru dibuat: " + getFullName());
    }

    // Methods
    public String getFullName() {
        return firstName + " " + lastName;
    }

    public long calculateYearsOfService() {
        return ChronoUnit.YEARS.between(hireDate, LocalDate.now());
    }

    public void getEmployeeInfo() {
        System.out.println("ID: " + employeeId + " | Nama: " + getFullName() + " | Departemen: " + department + " | Posisi: " + position + " | Gaji: Rp" + salary);
    }

    public void giveRaise(double percentage) {
        this.salary += this.salary * (percentage / 100);
        System.out.println(getFullName() + " mendapatkan kenaikan gaji " + percentage + "% → Gaji baru: Rp" + this.salary);
    }
}

// Implementasi class InitializationDemo
class InitializationDemo {
    int x = 10;
    String name = "Awal";
    static int counter = 0;

    {
        System.out.println("Blok inisialisasi instance dijalankan. Nilai x: " + x);
    }

    static {
        System.out.println("Blok statis dijalankan. Counter awal: " + counter);
    }

    public InitializationDemo() {
        counter++;
        System.out.println("Constructor dijalankan ke-" + counter);
        this.name = "Objek ke-" + counter;
        System.out.println("Objek dibuat dengan nama: " + name);
    }
}
