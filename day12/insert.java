class Node {
    int element;
    Node next;

    Node(int element) {
        this.element = element;
        next = null;
    }
}

public class insert {
    public static void main(String[] args) {

        Node head = new Node(10);

        head.next = new Node(20);
        head.next.next = new Node(30);
        head.next.next.next = new Node(40);

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.element + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }
}