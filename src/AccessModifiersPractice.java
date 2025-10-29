public class AccessModifiersPractice {
    public static void main(String[] args) {
        System.out.println("=== MASALAH DENGAN PUBLIC VARIABLES ===");

        // Latihan 1: Masalah public variable
        BadExample emp1 = new BadExample();
        emp1.name = "Jesen";
        emp1.age = 25;
        emp1.salary = 5000;
        emp1.email = "jesen@email.com";

        System.out.println("Sebelum data dirusak:");
        emp1.showData();

        // Data dirusak dari luar
        emp1.age = -10;
        emp1.salary = -9999;
        emp1.email = "bukan_email";
        System.out.println("\nSetelah data dirusak:");
        emp1.showData();

        System.out.println("\n=== ENCAPSULATION SOLUTION ===");

        // Latihan 2: Solusi dengan encapsulation
        GoodExample emp2 = new GoodExample("Andi", 30, 7000, "andi@email.com");
        emp2.showData();

        // Coba ubah dengan nilai tidak valid
        emp2.setAge(150); // tidak valid
        emp2.setEmail("invalidEmail"); // tidak valid
        emp2.setSalary(10000);

        System.out.println("\nSetelah percobaan ubah data:");
        emp2.showData();

        System.out.println("\n=== ACCESS MODIFIER COMBINATIONS ===");

        AccessModifierDemo demo = new AccessModifierDemo();
        demo.publicMethod();
        demo.defaultMethod();
        demo.protectedMethod();
        // demo.privateMethod(); // ERROR: Tidak bisa diakses dari luar class

        System.out.println("Field public: " + demo.publicField);
        System.out.println("Field default: " + demo.defaultField);
        System.out.println("Field protected: " + demo.protectedField);
        // System.out.println("Field private: " + demo.privateField); // ERROR

        System.out.println("\n=== GETTER/SETTER BEST PRACTICES ===");

        BankAccountSecure account = new BankAccountSecure("123456", 1000, "9999");
        account.deposit(500);
        account.checkBalance("9999");
        account.withdraw(200, "9999");
        account.checkBalance("9999");
    }
}

// ===== CLASS DEFINITIONS =====

class BadExample {
    public String name;
    public int age;
    public double salary;
    public String email;

    public void showData() {
        System.out.println("Nama: " + name + ", Usia: " + age + ", Gaji: " + salary + ", Email: " + email);
    }
}

class GoodExample {
    private String name;
    private int age;
    private double salary;
    private String email;

    public GoodExample(String name, int age, double salary, String email) {
        setName(name);
        setAge(age);
        setSalary(salary);
        setEmail(email);
    }

    // Getters
    public String getName() { return name; }
    public int getAge() { return age; }
    public double getSalary() { return salary; }
    public String getEmail() { return email; }

    // Setters dengan validasi
    public void setName(String name) {
        if (name == null || name.isEmpty()) {
            System.out.println("❌ Nama tidak boleh kosong!");
        } else {
            this.name = name;
        }
    }

    public void setAge(int age) {
        if (age < 17 || age > 65) {
            System.out.println("❌ Usia harus antara 17-65 tahun!");
        } else {
            this.age = age;
        }
    }

    public void setSalary(double salary) {
        if (salary <= 0) {
            System.out.println("❌ Gaji harus positif!");
        } else {
            this.salary = salary;
        }
    }

    public void setEmail(String email) {
        if (!email.contains("@")) {
            System.out.println("❌ Format email tidak valid!");
        } else {
            this.email = email;
        }
    }

    public void showData() {
        System.out.println("Nama: " + name + ", Usia: " + age + ", Gaji: " + salary + ", Email: " + email);
    }
}

class BankAccountSecure {
    private String accountNumber;
    private double balance;
    private String pin;
    private boolean isLocked;

    public BankAccountSecure(String accountNumber, double balance, String pin) {
        if (balance < 0) throw new IllegalArgumentException("Saldo tidak boleh negatif");
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.pin = pin;
        this.isLocked = false;
    }

    public void deposit(double amount) {
        if (isLocked) {
            System.out.println("❌ Akun dikunci!");
            return;
        }
        if (amount > 0) {
            balance += amount;
            System.out.println("✅ Berhasil deposit: " + amount);
        } else {
            System.out.println("❌ Nominal tidak valid");
        }
    }

    public void withdraw(double amount, String pin) {
        if (!validatePin(pin)) {
            System.out.println("❌ PIN salah!");
            lockAccount();
            return;
        }
        if (amount <= 0 || amount > balance) {
            System.out.println("❌ Nominal tidak valid atau saldo kurang");
            return;
        }
        balance -= amount;
        System.out.println("✅ Berhasil tarik tunai: " + amount);
    }

    public void checkBalance(String pin) {
        if (validatePin(pin)) {
            System.out.println("Saldo Anda: " + balance);
        } else {
            System.out.println("❌ PIN salah!");
        }
    }

    public void changePin(String oldPin, String newPin) {
        if (validatePin(oldPin)) {
            this.pin = newPin;
            System.out.println("✅ PIN berhasil diganti");
        } else {
            System.out.println("❌ PIN lama salah!");
        }
    }

    private boolean validatePin(String pin) {
        return this.pin.equals(pin);
    }

    private void lockAccount() {
        this.isLocked = true;
        System.out.println("⚠️ Akun dikunci karena percobaan gagal!");
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountStatus() {
        return isLocked ? "Locked" : "Active";
    }
}

class AccessModifierDemo {
    private String privateField = "Private";
    protected String protectedField = "Protected";
    String defaultField = "Default";
    public String publicField = "Public";

    private void privateMethod() {
        System.out.println("Private method called");
    }

    protected void protectedMethod() {
        System.out.println("Protected method called");
    }

    void defaultMethod() {
        System.out.println("Default method called");
    }

    public void publicMethod() {
        System.out.println("Public method called");
    }

    public void testAccess() {
        // Dapat mengakses semuanya di dalam class
        privateMethod();
        protectedMethod();
        defaultMethod();
        publicMethod();
        System.out.println(privateField + ", " + protectedField + ", " + defaultField + ", " + publicField);
    }
}
