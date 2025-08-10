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

public class Linkedlist03 {

	public static void main(String[] args) 
	{
		 Scanner scan=new Scanner(System.in);
		 int size=scan.nextInt();
		 int value1=scan.nextInt();
		 int value2=scan.nextInt();
		 int value3=scan.nextInt();
		 
		 Node a=new Node(value1);
		 Node b=new Node(value2);
		 Node c=new Node(value3);
		 
		 a.next=b;
		 b.next=c;
		 
		 Node temp=a;
		 while(temp!=null)
		 {
			 System.out.print(temp.data + " -> ");
			 temp=temp.next;
		 }
		 System.out.print("NULL");
		 
		 
		 

	}

}
