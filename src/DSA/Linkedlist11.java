

/*package DSA;

import java.util.Scanner;

class Node {
	int data;
	Node next;

	Node(int data) {
		this.data = data;
		this.next = null;
	}
}



public class Linkedlist11 
{

	public static void main(String[] args) 
	{
		Scanner scan=new Scanner(System.in);
		int size =scan.nextInt();
		
		
		int value =scan.nextInt();
		Node head=new Node(value);
		Node current =head;
		
		
		for(int i=2;i<=size;i++)
		{
			
	 
		 
		 
				value =scan.nextInt();
				Node newvalue=new Node(value);
				current.next=newvalue;
				current=newvalue;
	 
			 
		}
		
		System.out.println("Enter extra value");
		int value1 =scan.nextInt();
		Node newvalue1=new Node(value1);
		newvalue1.next=head;
		head=newvalue1;
		 
		
		
		Node temp=head;
		while(temp!=null)
		{
			System.out.print(temp.data + " -> ");
			temp=temp.next;
			 
		}
		System.out.println("NULL");
		

	}

}*/

package DSA;

import java.util.Scanner;

class Node {
    int data;
    Node next;
    Node prev;

    Node(int data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}

public class Linkedlist11 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        // Take the size of the linked list as input
        int size = scan.nextInt();
        
        // Take the first value to initialize the linked list
        int value = scan.nextInt();
        Node head = new Node(value);
        Node current = head;
        
        // Create the rest of the linked list
        for (int i = 2; i <= size; i++) {
            value = scan.nextInt();
            Node newvalue = new Node(value);
            current.next = newvalue;
            current = newvalue;
        }
        
        // Print even numbers from the linked list
        System.out.println("Even numbers in the linked list are:");
        Node temp = head;
        boolean foundEven = false;  // To track if there are any even numbers
        while (temp != null) {
            if (temp.data % 2 == 0) {  // Check if the data is even
                System.out.print(temp.data + " -> ");
                foundEven = true;
            }
            temp = temp.next;
        }
        System.out.println("NULL");

        if (!foundEven) {
            System.out.println("No even numbers found.");
        } else {
            System.out.println();  // Just to end the output with a new line.
        }
    }
}

