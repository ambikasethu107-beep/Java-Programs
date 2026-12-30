import java.util.Scanner;

class BankAccount {
    private String accountNumber;
    private String holderName;
    private double balance;

    public BankAccount(String accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = Math.max(0, balance);
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit Successful");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal Successful");
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    public void displayDetails() {
        System.out.println("Account Holder: " + holderName);
        System.out.printf("Final Balance: %.0f%n", balance);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String accNo = sc.next();
        String name = sc.next();
        double bal = sc.nextDouble();
        double dep = sc.nextDouble();
        double wit = sc.nextDouble();

        BankAccount acc = new BankAccount(accNo, name, bal);
        acc.deposit(dep);
        acc.withdraw(wit);
        acc.displayDetails();
    }
}
