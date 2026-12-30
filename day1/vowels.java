import java.util.Scanner;
class Vowels{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a litter");
        char letter=sc.next().charAt(0);
        switch (letter){
            case'a':
            System.out.println("a is vowels");
            break;
            case'e':
            System.out.println("e is vowels");
            break;
            case'i':
            System.out.println("i is vowels");
            break;
            case'o':
            System.out.println("o is vowels");
            break;
            case'u':
            System.out.println("u is vowels");
            break;
            default:
                System.out.println("Consonant");
                break;
                }
    }
}