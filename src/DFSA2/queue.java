package DFSA2;

import java.util.*;

public class queue {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		Scanner scan=new Scanner(System.in);
		System.out.println("enter size");
		int size=scan.nextInt();
		
		Queue<Integer> queue=new LinkedList<>();
		
		
		
		int count=0;
		for(int i=1;i<=size;i++)
		{
			System.out.println("enter "  + i + "'st " + "value" );
			int a=scan.nextInt();
			
			queue.offer(a);
			count++;
		}
		
		 
        
        System.out.println("Queue after inserting values: " + count);
        
		

	}

}
