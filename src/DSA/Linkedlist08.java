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

public class Linkedlist08 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int size = scan.nextInt();

		int value = scan.nextInt();
		Node head = new Node(value);
		Node current = head;

		for (int i = 2; i <= size; i++) {
			value = scan.nextInt();
			Node newNode = new Node(value);
			current.next = newNode;
			current = newNode;
		}

		System.out.println("Enter another value to insert at the beginning:");
		int newValue = scan.nextInt();
		Node firsthead = new Node(newValue);

		// Fix is here://link at first
		firsthead.next = head;
		head = firsthead;
		
		
		
		System.out.println("Enter another value to insert at the ending:");
		int newValue1 = scan.nextInt();
		Node lasthead = new Node(newValue1);
		
		current.next = lasthead;
		current = lasthead;

		
		
		
		
		
		Node temp = head;
		while (temp != null) {
			System.out.print(temp.data + " -> ");
			temp = temp.next;
		}

		System.out.println("NULL");
	}
}
