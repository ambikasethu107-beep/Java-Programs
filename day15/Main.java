import java.util.*;
class Node {
    int data;
    Node prev, next;

    Node(int data) {
        this.data = data;
    }
}

public class Main {

    static Node head = null;
    static Node tail = null;
    static void insertBeginning(int data) {
        Node n = new Node(data);

        if (head == null) {
            head = tail = n;
        } else {
            n.next = head;
            head.prev = n;
            head = n;
        }
    }

    static void insertEnd(int data) {
        Node n = new Node(data);

        if (head == null) {
            head = tail = n;
        } else {
            tail.next = n;
            n.prev = tail;
            tail = n;
        }
    }

    
    static void search(int data) {
        Node temp = head;

        while (temp != null) {
            if (temp.data == data) {
                System.out.println("Found");
                return;
            }
            temp = temp.next;
        }

        System.out.println("Not Found");
    }

    static void forward() {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    static void backward() {
        Node temp = tail;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.prev;
        }
        System.out.println();
    }

    public static void main(String[] args) {

        insertBeginning(20);
        insertBeginning(10);

        insertEnd(30);
        insertEnd(40);

        System.out.println("Forward Traversal:");
        forward();

        System.out.println("Backward Traversal:");
        backward();

        System.out.println("Search:");
        search(60);
    }
}
