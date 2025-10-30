// Program: Java Applications Using Spring and Hibernate Concepts (Simplified)
// Runs directly in Bytexl or any Java IDE

// -------------------- Part A: Dependency Injection --------------------
interface MessageService {
    void sendMessage(String message);
}

class EmailService implements MessageService {
    public void sendMessage(String message) {
        System.out.println("Email Sent: " + message);
    }
}

class Notification {
    private MessageService service;

    // Dependency Injection via constructor
    public Notification(MessageService service) {
        this.service = service;
    }

    public void notifyUser(String message) {
        service.sendMessage(message);
    }
}

// -------------------- Part B: CRUD Operations (Simulated Hibernate) --------------------
class Student {
    int id;
    String name;
    String subject;
    int marks;

    public Student(int id, String name, String subject, int marks) {
        this.id = id;
        this.name = name;
        this.subject = subject;
        this.marks = marks;
    }

    public String toString() {
        return id + " | " + name + " | " + subject + " | " + marks;
    }
}

class StudentDatabase {
    java.util.List<Student> students = new java.util.ArrayList<>();

    public void create(Student s) {
        students.add(s);
        System.out.println("Student Added: " + s);
    }

    public void read() {
        System.out.println("All Students:");
        for (Student s : students)
            System.out.println(s);
    }

    public void update(int id, int newMarks) {
        for (Student s : students) {
            if (s.id == id) {
                s.marks = newMarks;
                System.out.println("Updated Marks for " + s.name + ": " + s.marks);
                return;
            }
        }
        System.out.println("Student not found!");
    }

    public void delete(int id) {
        students.removeIf(s -> s.id == id);
        System.out.println("Deleted Student ID: " + id);
    }
}

// -------------------- Part C: Transaction Management Simulation --------------------
class Account {
    String name;
    double balance;

    public Account(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    public String toString() {
        return name + " | Balance: ₹" + balance;
    }
}

class BankSystem {
    java.util.List<Account> accounts = new java.util.ArrayList<>();

    public void addAccount(Account acc) {
        accounts.add(acc);
    }

    public void showAccounts() {
        for (Account acc : accounts)
            System.out.println(acc);
    }

    public void transfer(String from, String to, double amount) {
        Account sender = null, receiver = null;

        for (Account acc : accounts) {
            if (acc.name.equals(from)) sender = acc;
            if (acc.name.equals(to)) receiver = acc;
        }

        if (sender == null || receiver == null) {
            System.out.println("Transaction Failed: Invalid account name!");
            return;
        }

        if (sender.balance < amount) {
            System.out.println("Transaction Failed: Insufficient funds!");
            return;
        }

        // Transaction start
        sender.balance -= amount;
        receiver.balance += amount;
        // Transaction end
        System.out.println("Transaction Successful! ₹" + amount + " transferred from " + from + " to " + to);
    }
}

// -------------------- MAIN PROGRAM --------------------
public class Main {
    public static void main(String[] args) {

        System.out.println("=== Part A: Dependency Injection ===");
        MessageService emailService = new EmailService();
        Notification notification = new Notification(emailService);
        notification.notifyUser("Welcome to Dependency Injection Example!");

        System.out.println("\n=== Part B: CRUD Operations (Simulated Hibernate) ===");
        StudentDatabase db = new StudentDatabase();
        db.create(new Student(1, "Ravi", "Math", 85));
        db.create(new Student(2, "Priya", "Science", 90));
        db.read();
        db.update(1, 92);
        db.delete(2);
        db.read();

        System.out.println("\n=== Part C: Transaction Management Simulation ===");
        BankSystem bank = new BankSystem();
        bank.addAccount(new Account("Aman", 10000));
        bank.addAccount(new Account("Neha", 8000));
        bank.showAccounts();
        bank.transfer("Aman", "Neha", 2000);
        bank.showAccounts();
    }
}
