
import java.util.*;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        boolean upper = false;
        boolean lower = false;
        boolean digit = false;

        for (int i = 0; i < password.length(); i++) {

            char ch = password.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {
                upper = true;
            }
            else if (ch >= 'a' && ch <= 'z') {
                lower = true;
            }
            else if (ch >= '0' && ch <= '9') {
                digit = true;
            }
        }

        if (upper && lower && digit) {
            System.out.println("Strong password");
        }
        else {
            System.out.println("Weak password");
        }
    }
}
