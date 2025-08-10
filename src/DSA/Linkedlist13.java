package DSA;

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
public class Linkedlist13 {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		
		 Scanner scan = new Scanner(System.in);
	     int size = scan.nextInt();
	     
	     int value = scan.nextInt();
	     Node head=new Node(value);
	     Node current=head;
	     
	     for(int i=2;i<=size;i++)
	     {
	    	 value = scan.nextInt();
		     Node newvalue=new Node(value);
		     current.next=newvalue;
		     
		     current=newvalue;
	     }
	     
	     Node temp=head;
	     while(temp!=null)
	     {
	    	 System.out.print(temp.data + " - > ");
	    	 temp=temp.next;
	     }
	     System.out.println("null");
	     
	     temp=head;
	     while(temp!=null && temp.next!=null)
	     {
	    	  
	    	 temp=temp.next;
	     }
 
	     
	  
	     while(temp!=null)
	     {
	    	 System.out.print(temp.data + " - > ");
	    	 temp=temp.prev;
	     }
	     System.out.println("null");

	}

}
