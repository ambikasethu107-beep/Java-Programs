
import java.util.Scanner;

class Node {
    int id;
    Node next;

    Node(int id) {
        this.id = id;
        next = null;
    }
}

public class CollegeEvent {

    static Node head = null;

    static void insertBeginning(int id) {
        Node newNode = new Node(id);
        newNode.next = head;
        head = newNode;
        System.out.println("Student Registered Successfully");
    }

    static void insertEnd(int id) {
        Node newNode = new Node(id);

        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;

            while (temp.next != null) {
                temp = temp.next;
            }

            temp.next = newNode;
        }

        System.out.println("Student Registered Successfully");
    }

    static void delete(int id) {
        if (head == null) {
            System.out.println("No Registrations Available");
            return;
        }

        if (head.id == id) {
            head = head.next;
            System.out.println("Registration Cancelled Successfully");
            return;
        }

        Node temp = head;

        while (temp.next != null && temp.next.id != id) {
            temp = temp.next;
        }

        if (temp.next == null) {
            System.out.println("Registration ID Not Found");
        } else {
            temp.next = temp.next.next;
            System.out.println("Registration Cancelled Successfully");
        }
    }

    static void search(int id) {
        Node temp = head;

        while (temp != null) {
            if (temp.id == id) {
                System.out.println("Registration ID " + id + " Found");
                return;
            }
            temp = temp.next;
        }

        System.out.println("Registration ID Not Found");
    }

    static void display() {
        if (head == null) {
            System.out.println("No Registrations Available");
            return;
        }

        Node temp = head;

        System.out.println("Registered Students:");

        while (temp != null) {
            System.out.print(temp.id + " -> ");
            temp = temp.next;
        }

        System.out.println("NULL");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Register at Beginning");
            System.out.println("2. Register at End");
            System.out.println("3. Cancel Registration");
            System.out.println("4. Search Registration");
            System.out.println("5. Display Registrations");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            if (choice == 6) {
                System.out.println("Thank You!");
                break;
            }

            if (choice >= 1 && choice <= 4) {
                System.out.print("Enter Registration ID: ");
                int id = sc.nextInt();

                switch (choice) {
                    case 1:
                        insertBeginning(id);
                        break;
                    case 2:
                        insertEnd(id);
                        break;
                    case 3:
                        delete(id);
                        break;
                    case 4:
                        search(id);
                        break;
                }
            } else if (choice == 5) {
                display();
            } else {
                System.out.println("Invalid Choice");
            }
        }

        sc.close();
    }
}
