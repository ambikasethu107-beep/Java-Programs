import java.util.Scanner;

class Node {
    int element;
    Node next;

    Node(int element) {
        this.element = element;
        next = null;
    }
}

public class delete {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);
        head.next.next.next = new Node(40);

        System.out.print("Enter delete value: ");
        int key = sc.nextInt();

        Node temp = head;
        Node prev = null;

        while (temp != null) {

            if (temp.element == key) {
                if (prev == null) {
                    head = temp.next;
                } else {
                    prev.next = temp.next;
                }
                break;
            }

            prev = temp;
            temp = temp.next;
        }

        temp = head;

        System.out.print("LinkedList: ");

        while (temp != null) {
            System.out.print(temp.element + " -> ");
            temp = temp.next;
        }

        System.out.println("null");

        sc.close();
    }
}