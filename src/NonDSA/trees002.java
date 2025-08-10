package NonDSA;

 
import java.util.*;

 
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

public class trees002 {
	
	Node root;

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		
		Trees tree=new Trees();
		
		tree.root=new Node(1);
		tree.root.left=new Node(2);
		tree.root.right=new Node(3);
		
		tree.root.left.left=new Node(4);
		tree.root.left.right=new Node(5);
		
		tree.root.right.left=new Node(3);
		tree.root.right.right=new Node(3);
		
		System.out.println("IN-ORDER TRAVERSAL");
		
		tree.inorder(tree.root);
		
		
		

	}
	void inorder(Node node)
	{
		if(node!=null)
		{

			inorder(node.left);
			System.out.println(node.data + " ");
			inorder(node.left);
		}
	}

}
