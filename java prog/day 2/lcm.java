import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        int x = a, y = b;
        //while (b != 0) 
        Math.max(a,b);
            int temp = b;
            b = a % b;
            a = temp;
        
        int lcm = (x * y) /a;

        System.out.println(lcm);
    }
    }
