package DSA;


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


public class Linkedlist01 
{
	
	

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		
		Node first=new Node(10);
		Node second=new Node(20);
		Node third=new Node(30);
		
		
		first.next=second;
		second.next=third;
		
		Node temp=first;	
		while(temp!=null)
		{
			System.out.print(temp.data + " -> ");
			temp=temp.next;
		}
		System.out.println("NULL");

	}

}
