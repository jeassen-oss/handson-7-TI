import java.util.ArrayList;
import java.util.Date;
import java.util.Random;

public class InstanceMembersPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Instance Variables & Methods
         *
         * Tujuan: memahami instance variables, instance methods,
         * dan perbedaannya dengan static members.
         */

        // ===== INSTANCE VARIABLES BASICS =====
        System.out.println("=== INSTANCE VARIABLES BASICS ===");

        // Buat beberapa object BankAccount
        BankAccount acc1 = new BankAccount("Andi", "Tabungan", 5000);
        BankAccount acc2 = new BankAccount("Budi", "Giro", 2000);
        BankAccount acc3 = new BankAccount("Citra", "Deposito", 10000);

        // Tampilkan saldo masing-masing account
        acc1.displayBalance();
        acc2.displayBalance();
        acc3.displayBalance();

        // Lakukan transaksi pada masing-masing account
        acc1.deposit(3000);
        acc2.withdraw(500);
        acc3.deposit(2000);

        // Tampilkan saldo setelah transaksi
        System.out.println("\n=== Setelah Transaksi ===");
        acc1.displayBalance();
        acc2.displayBalance();
        acc3.displayBalance();

        // Tunjukkan bahwa perubahan satu object tidak mempengaruhi yang lain
        System.out.println("\nPerubahan saldo Andi tidak mempengaruhi saldo Citra atau Budi.");

        // ===== INSTANCE METHODS ADVANCED =====
        System.out.println("\n=== INSTANCE METHODS ADVANCED ===");

        // Demonstrasikan method bisnis
        acc1.calculateInterest(0.05);
        acc2.calculateInterest(0.03);

        // ===== METHOD INTERACTION =====
        System.out.println("\n=== METHOD INTERACTION ===");
        acc1.printStatement(); // Method ini memanggil method lain di dalam class yang sama

        // ===== OBJECT COLLABORATION =====
        System.out.println("\n=== OBJECT COLLABORATION ===");

        // Buat transfer antar akun
        acc1.transfer(acc2, 1000);
        acc2.transfer(acc3, 500);

        // Tampilkan hasil akhir
        acc1.displayBalance();
        acc2.displayBalance();
        acc3.displayBalance();

        // Print riwayat transaksi
        System.out.println("\n=== HISTORY TRANSAKSI ===");
        acc1.printStatement();
        acc2.printStatement();
        acc3.printStatement();
    }
}

// ===== CLASS BankAccount =====
class BankAccount {
    // Instance variables
    private String accountNumber;
    private String accountHolderName;
    private double balance;
    private String accountType;
    private boolean isActive;
    private ArrayList<Transaction> transactions = new ArrayList<>();

    // Constructor utama
    public BankAccount(String accountHolderName, String accountType, double initialBalance) {
        this.accountNumber = generateAccountNumber();
        this.accountHolderName = accountHolderName;
        this.accountType = accountType;
        this.balance = initialBalance;
        this.isActive = true;
        recordTransaction("CREATE", initialBalance, "Akun baru dibuat");
    }

    // Overloaded constructor tanpa saldo awal
    public BankAccount(String accountHolderName, String accountType) {
        this(accountHolderName, accountType, 0);
    }

    // Generate random account number
    private String generateAccountNumber() {
        Random rand = new Random();
        return "ACC" + (10000 + rand.nextInt(90000));
    }

    // ===== Instance Methods =====
    public void deposit(double amount) {
        if (!isActive) {
            System.out.println("Akun tidak aktif. Tidak dapat melakukan deposit.");
            return;
        }
        balance += amount;
        recordTransaction("DEPOSIT", amount, "Setoran tunai");
        System.out.println(accountHolderName + " menabung sebesar Rp " + amount);
    }

    public void withdraw(double amount) {
        if (!isActive) {
            System.out.println("Akun tidak aktif. Tidak dapat melakukan penarikan.");
            return;
        }
        if (canWithdraw(amount)) {
            balance -= amount;
            recordTransaction("WITHDRAW", amount, "Penarikan tunai");
            System.out.println(accountHolderName + " menarik sebesar Rp " + amount);
        } else {
            System.out.println("Saldo tidak cukup untuk penarikan.");
        }
    }

    public void transfer(BankAccount target, double amount) {
        if (!isActive || !target.isActive) {
            System.out.println("Salah satu akun tidak aktif. Transfer gagal.");
            return;
        }
        if (canWithdraw(amount)) {
            this.balance -= amount;
            target.balance += amount;
            recordTransaction("TRANSFER_OUT", amount, "Transfer ke " + target.accountHolderName);
            target.recordTransaction("TRANSFER_IN", amount, "Transfer dari " + this.accountHolderName);
            System.out.println(accountHolderName + " mentransfer Rp " + amount + " ke " + target.accountHolderName);
        } else {
            System.out.println("Saldo tidak mencukupi untuk transfer.");
        }
    }

    public void activateAccount() {
        isActive = true;
    }

    public void deactivateAccount() {
        isActive = false;
    }

    public boolean canWithdraw(double amount) {
        return balance >= amount;
    }

    public void calculateInterest(double rate) {
        double interest = balance * rate;
        balance += interest;
        recordTransaction("INTEREST", interest, "Bunga ditambahkan");
        System.out.println("Bunga sebesar Rp " + interest + " ditambahkan ke akun " + accountHolderName);
    }

    public void displayBalance() {
        System.out.println("[" + accountNumber + "] " + accountHolderName + " - Saldo: Rp " + balance);
    }

    public void printStatement() {
        System.out.println("\n=== Rekening: " + accountHolderName + " (" + accountNumber + ") ===");
        for (Transaction t : transactions) {
            System.out.println(t);
        }
        System.out.println("Saldo akhir: Rp " + balance);
    }

    public String getAccountStatus() {
        return isActive ? "Aktif" : "Nonaktif";
    }

    private void recordTransaction(String type, double amount, String description) {
        transactions.add(new Transaction(type, amount, description));
    }
}

// ===== CLASS Transaction =====
class Transaction {
    private static int counter = 1000;
    private String transactionId;
    private String type;
    private double amount;
    private Date timestamp;
    private String description;

    public Transaction(String type, double amount, String description) {
        this.transactionId = "TX" + (counter++);
        this.type = type;
        this.amount = amount;
        this.timestamp = new Date();
        this.description = description;
    }

    @Override
    public String toString() {
        return transactionId + " | " + type + " | Rp " + amount + " | " + timestamp + " | " + description;
    }
}

// ===== CLASS Customer =====
class Customer {
    private String customerId;
    private String name;
    private String phone;
    private String email;
    private ArrayList<BankAccount> accounts = new ArrayList<>();

    public Customer(String customerId, String name, String phone, String email) {
        this.customerId = customerId;
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    public void addAccount(BankAccount acc) {
        accounts.add(acc);
    }

    public void listAccounts() {
        System.out.println("\nAkun milik " + name + ":");
        for (BankAccount acc : accounts) {
            acc.displayBalance();
        }
    }
}
