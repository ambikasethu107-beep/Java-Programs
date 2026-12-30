import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String name = sc.nextLine();
        int n = sc.nextInt();

        char ch = Character.toUpperCase(name.charAt(0));

        if (ch == 'S') {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {

                    if (i == 0 || i == n/2 || i == n-1 ||
                       (i < n/2 && j == 0) ||
                       (i > n/2 && j == n-1)) {
                        System.out.print(" * ");
                    } else {
                        System.out.print(" ");
                    }
                }
                System.out.println();
            }
        }

        sc.close();
    }
}