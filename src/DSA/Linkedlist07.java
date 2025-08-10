package DSA;

import java.util.Scanner;




class Node
{
	int data;
	Node next;
	
	Node(int data)
	{
		this.data=data;
		this.next=null;
		
	}
}

public class Linkedlist07 

{

	public static void main(String[] args) 
	
	{
		 
		
		Scanner scan=new Scanner(System.in);
		int size=scan.nextInt();
		
		if(size<=0)
		{
			System.out.print("list has no size");
			return;
		}
		
		//creating head
		int value=scan.nextInt();
		Node head=new Node(value);
		Node current=head;
		
		
		for(int i=2;i<=size;i++)
		{
			System.out.print("enter the value" + i  + "  ");
			value=scan.nextInt();
			Node newNode=new Node(value);
			current.next=newNode;
			current=newNode;
			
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
