import java.util.*;

class Node {
    int element;
    Node next;

    Node(int element) {
        this.element = element;
        this.next = null;
    }
}

public class linkedlist {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Node head = null;
        Node tail = null;

        System.out.print("Enter tha values: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {

            System.out.print("Enter value: ");
            int value = sc.nextInt();

            Node newNode = new Node(value);

            if (head == null) {
                head = newNode;
                tail = newNode;
            }
            else {
                tail.next = newNode;
                tail = newNode;
            }
        }

        System.out.println("LinkedList:");

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.element + " -> ");
            temp = temp.next;
        }

        System.out.println("null");

    }
}