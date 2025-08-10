package DSA;

import java.util.Scanner;

public class arrays02 {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub

		
		 Scanner scan = new Scanner(System.in);

	        // Read the size of the linked list
	        int size = scan.nextInt();
	        
	        int[] a=new int[size];
	        
	        for(int i=0;i<size;i++)
	        {
	        	a[i]=scan.nextInt();
	        }
	        
	        for(int i=0;i<size;i++)
	        {
	        	System.out.println(a[i]); 
	        }
	        
	}

}
