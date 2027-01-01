import java.util.*;
public class Main {
    public static void main(String[] args) {

        int a[] = {10, 20, 30, 40, 50};
        int key = 60;
        int found = 0;

        for (int i = 0; i < a.length; i++) {

            if (a[i] == key) {
                System.out.println("Element Found");
                System.out.println("Position: " + (i + 1));
                found = 1;
                break;
            }
        }

        if (found == 0) {
            System.out.println("Element Not Found");
        }
    }
}
