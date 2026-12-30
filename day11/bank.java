
class BankAccount {
    void interest() {
        System.out.println("Bank Interest: 5%");
    }
}

class SBI extends BankAccount {
    void interest() {
        System.out.println("SBI Interest: 7%");
    }
}

class HDFC extends BankAccount {
    void interest() {
        System.out.println("HDFC Interest: 8%");
    }
}

public class bank {
    public static void main(String[] args) {

        BankAccount b1 = new SBI();
        BankAccount b2 = new HDFC();

        b1.interest();
        b2.interest();
    }
}
