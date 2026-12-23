import java.util.Scanner;

class Node {
    int requestID, priority;
    Node next;

    Node(int id, int p) {
        requestID = id;
        priority = p;
    }
}

class PriorityQueue {
    Node head;
    int counter = 1;

    public void enqueue(int p) {
        Node newNode = new Node(counter++, p);
        if (head == null || p > head.priority) {
            newNode.next = head;
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null && current.next.priority >= p) {
                current = current.next;
            }
            newNode.next = current.next;
            current.next = newNode;
        }
        System.out.println("Added customer #" + newNode.requestID);
    }

    public void dequeue() {
        if (head == null) {
            System.out.println("Queue is empty");
        } else {
            System.out.println("Removed customer #" + head.requestID + " (" + head.priority + ")");
            head = head.next;
        }
    }

    public void printQueue() {
        Node current = head;
        System.out.print("Queue: ");
        while (current != null) {
            System.out.print(current.requestID + "(" + current.priority + ") ");
            current = current.next;
        }
        System.out.println();
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PriorityQueue pq = new PriorityQueue();
        int choice;

        do {
            System.out.println("1. Add a customer\n2. Remove a customer\n3. Show the queue\n4. Exit");
            System.out.print("Your choice? ");
            choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter priority? ");
                pq.enqueue(sc.nextInt());
            } else if (choice == 2) {
                pq.dequeue();
            } else if (choice == 3) {
                pq.printQueue();
            }
        } while (choice != 4);
    }
}
