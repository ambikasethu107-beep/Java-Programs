
import java.util.Scanner;

class BankAccount {
    private String name;
    private String accountNumber;
    private double balance;

    BankAccount(String name, String accountNumber, double balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public void debit(double amount) {
        balance -= amount;
    }

    public void credit(double amount) {
        balance += amount;
    }

    public void display() {
        System.out.println("Customer: " + name);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}

class UPIPayment {
    private String pin;

    UPIPayment(String pin) {
        this.pin = pin;
    }

    public boolean verifyPin(String enteredPin) {
        return pin.equals(enteredPin);
    }

    public void transfer(BankAccount sender,
                         BankAccount receiver,
                         String enteredPin,
                         double amount) {

        if (!verifyPin(enteredPin)) {
            System.out.println("UPI Transaction Failed");
            System.out.println("Reason: Invalid UPI PIN");
            return;
        }

        if (amount <= 0 || sender.getBalance() < amount) {
            System.out.println("UPI Transaction Failed");
            System.out.println("Reason: Insufficient Balance or Invalid Amount");
            return;
        }

        sender.debit(amount);
        receiver.credit(amount);

        System.out.println("UPI Transaction Successful");
        System.out.println();
        System.out.println("Sender: " + sender.getName());
        System.out.println("Receiver: " + receiver.getName());
        System.out.println("Transferred Amount: " + amount);
        System.out.println("Sender Balance: " + sender.getBalance());
        System.out.println("Receiver Balance: " + receiver.getBalance());
    }
}

class DebitCardPayment {
    public void pay(BankAccount account, double amount) {
        if (amount > 0 && account.getBalance() >= amount) {
            account.debit(amount);
            System.out.println("Debit Card Payment Successful");
            System.out.println("Remaining Balance: " + account.getBalance());
        } else {
            System.out.println("Debit Card Payment Failed");
        }
    }
}

public class BankingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String name1 = sc.nextLine();
        String acc1 = sc.nextLine();
        double balance1 = sc.nextDouble();
        String pin1 = sc.next();

        sc.nextLine();

        String name2 = sc.nextLine();
        String acc2 = sc.nextLine();
        double balance2 = sc.nextDouble();
        String pin2 = sc.next();

        String enteredPin = sc.next();
        double amount = sc.nextDouble();

        BankAccount sender =
            new BankAccount(name1, acc1, balance1);

        BankAccount receiver =
            new BankAccount(name2, acc2, balance2);

        UPIPayment upi = new UPIPayment(pin1);

        upi.transfer(sender, receiver, enteredPin, amount);

        sc.close();
    }
}
