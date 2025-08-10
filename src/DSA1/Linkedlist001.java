package DSA1;

import java.util.Scanner;


class Node {
    int data;
    Node next;
    Node prev; // This is essential for the doubly linked list

    Node(int data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}
public class Linkedlist001 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scan = new Scanner(System.in);

        // Read the size of the linked list
        int size = scan.nextInt();

        // Read the first node value and create the head node
        int value = scan.nextInt();
        Node head = new Node(value);
        Node current = head;

        // Create the rest of the linked list nodes
        for (int i = 2; i <= size; i++) {
            value = scan.nextInt();
            Node newValue = new Node(value);

            // Set the 'next' pointer of the current node to the new node
            current.next = newValue;
            // Set the 'prev' pointer of the new node to the current node
            newValue.prev = current;

            // Move the current pointer to the new node
            current = newValue;
        }

        // Print the doubly linked list (forward direction)
        System.out.println("Forward Traversal:");
        // Traverse forward
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " <-> ");
            temp = temp.next;
        }
        System.out.println("NULL");
        
        
        
        
        

     
       
        // Traverse to the last node
        temp = head;
        while (temp != null && temp.next != null) {
            temp = temp.next;
        }

        
        
        
        
        
        // Print the doubly linked list (backward direction)
        System.out.println("Backward Traversal:");
        // Traverse backward
        while (temp != null) {
            System.out.print(temp.data + " <-> ");
            temp = temp.prev;
        }
        System.out.println("NULL");

	}

}
