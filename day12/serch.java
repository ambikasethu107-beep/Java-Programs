import java.util.Scanner;

class Node {
    int element;
    Node next;

    Node(int element) {
        this.element = element;
        this.next = null;
    }
}

public class serch {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Node head = null;
        Node tail = null;

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        // Insertion
        for (int i = 1; i <= n; i++) {

            System.out.print("Enter value: ");
            int value = sc.nextInt();

            Node newNode = new Node(value);

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }

        // Searching
        System.out.print("Enter search element: ");
        int search = sc.nextInt();

        Node temp = head;
        boolean found = false;

        while (temp != null) {

            if (temp.element == search) {
                found = true;
                break;
            }

            temp = temp.next;
        }

        if (found) {
            System.out.println("Element Found");
        } else {
            System.out.println("Element Not Found");
        }

        sc.close();
    }
}