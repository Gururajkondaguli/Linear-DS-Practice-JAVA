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

public class Linkedlist02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter all three values");
		Scanner scan = new Scanner(System.in);

 
		int value1 = scan.nextInt();
		int value2 = scan.nextInt();
	 

		// Create the nodes
		Node a = new Node(value1);
		Node b = new Node(value2);
	 
		a.next = b;
		 
		Node temp = a;
		while (temp != null) 
		{
			System.out.print(temp.data + " -> ");
			temp = temp.next;
		}
		 

	}

}
