interface Bank {

    void deposit(int amount);

    void withdraw(int amount);
}

class SBI implements Bank {

    int balance = 1000;

    public void deposit(int amount) {

        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Deposit Success");
        } else {
            System.out.println("Invalid Amount");
        }
    }

    public void withdraw(int amount) {

        if (amount > 0 && balance - amount >= 500) {
            balance = balance - amount;
            System.out.println("Withdraw Success");
        } else {
            System.out.println("Minimum Balance Required");
        }
    }
}

public class payment {

    public static void main(String[] args) {

        SBI obj = new SBI();

        obj.deposit(2000);
        obj.withdraw(1000);

        System.out.println("Final Balance: " + obj.balance);
    }
}