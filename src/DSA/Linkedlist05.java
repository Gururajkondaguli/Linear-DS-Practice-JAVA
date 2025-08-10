/*
 * package DSA;
 * 
 * import java.util.Scanner;
 * 
 * class Node { int data; Node next; Node(int data) { this.data=data;
 * this.next=null; } }
 * 
 * public class Linkedlist05 {
 * 
 * public static void main(String[] args) { // TODO Auto-generated method stub
 * Scanner scan=new Scanner(System.in); int value1=scan.nextInt(); int
 * value2=scan.nextInt(); int value3=scan.nextInt();
 * 
 * Node a=new Node(value1); Node b=new Node(value2); Node c=new Node(value3);
 * 
 * a.next=b; b.next=c;
 * 
 * Node temp=a; while(temp!=null) { System.out.print(temp.data + " -> ");
 * temp=temp.next; } System.out.println("Null");
 * 
 * 
 * 
 * }
 * 
 * }
 */


 package DSA;

import java.util.Scanner;

class Node {
    int data;
    Node next;
    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class Linkedlist05 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter the number of nodes: ");
        int n = scan.nextInt();

        if (n <= 0) {
            System.out.println("Linked list is empty.");
            return;
        }

        System.out.print("Enter value 1: ");
        int value = scan.nextInt();
        Node head = new Node(value);
        Node current = head;

        for (int i = 2; i <= n; i++) {
            System.out.print("Enter value " + i + ": ");
            value = scan.nextInt();
            Node newNode = new Node(value);
            current.next = newNode;
            current = newNode;
        }

        // Printing the linked list
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("Null");

        scan.close();
    }
}
