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





public class Linkedlist09 {
	
	public static int countnode(Node head) 
	{
		// TODO Auto-generated method stub
		int count=0;
		Node current=head;
		while(current!=null)
		{
			count++;
			current=current.next;
		}
		return count;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scan=new Scanner(System.in);
		int size=scan.nextInt();
		
		
		int value=scan.nextInt();
		Node head=new Node(value);
		Node current=head;
		
		
		for(int i=2;i<=size;i++)
		{
			 value=scan.nextInt();
			Node newNode=new Node(value);
			current.next=newNode;
			current=newNode;
		}
		
		Node temp = head;
		while (temp != null) {
			System.out.print(temp.data + " -> ");
			temp = temp.next;
		}

		System.out.println("NULL");
		
		
		
		
		int b=countnode(head);
		System.out.println(b);
		
		
		
		
		

	}



}
