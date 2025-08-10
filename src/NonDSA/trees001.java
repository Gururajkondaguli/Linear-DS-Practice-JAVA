package NonDSA;

import java.util.Scanner;

class Node
{
	int data;
	Node left;
	Node right;
	
	
	Node(int data)
	{
		this.data=data;
		this.left=null;
		this.right=null;
	}
}


public class trees001 {
	
	Node root;

	void inorder(Node c)
	{
		if(c!=null)
		{
			inorder(c.left);
			System.out.println(c.data);
			inorder(c.right);
		}
		
	}
	public static void main(String[] args) 
	
	{
		// TODO Auto-generated method stub
		
		Trees a=new Trees();
		
		
		
		Scanner scan=new Scanner(System.in);
		int size=scan.nextInt();
		
		int a1=scan.nextInt();
		
		
		while()
		{
			
		}
		a.root=new Node(a1);
		
		a.root.left=new Node(a1);
		a.root.right=new Node(1);
		
		
		a.root.left.left=new Node(1);
		a.root.left.right=new Node(1);
		
		a.root.right.left=new Node(1);
		a.root.right.right=new Node(1);
		
		
		a.inorder(a.root);
		
		

	}
	
	

}
