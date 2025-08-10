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
public class Linkedlist10 {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		
		Scanner scan=new Scanner(System.in);
		int size=scan.nextInt();
		
		
		int value=scan.nextInt();
		Node head=new Node(value);
		Node current=head;
		
		for(int i=2;i<=size;i++)
		{
			value=scan.nextInt();
			Node newValue=new Node(value);
			
			current.next=newValue;
			current=newValue;
		}

		
		Node temp=head;
		while(temp!=null)
		{
			System.out.print(temp.data + " -> ");
			temp=temp.next;
		}
		System.out.println("NULL");
	}

}
