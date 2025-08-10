package DSA;

class Node {
    int data;       // The value in the node
    Node next;      // Pointer to the next node

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class Linkedlist
{
    public static void main(String[] args) {
        // Create 3 nodes
        Node first = new Node(10);
        Node second = new Node(20);
        Node third = new Node(30);

        // Link them together
        first.next = second;
        second.next = third;

        // Print the linked list
        Node temp = first;
        while (temp != null) {
            System.out.print(temp.data + " → ");
            temp = temp.next;
        }
       
    }
}
