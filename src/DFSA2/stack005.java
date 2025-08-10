package DFSA2;

import java.util.Scanner;
import java.util.Stack;

public class stack005 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  Scanner b=new Scanner(System.in);
		  int size=b.nextInt();
		
		
		Stack<Integer> a=new Stack<>();
	
		for(int i=0;i<=size;i++)
		{
			int value=b.nextInt();
			a.push(value);
		}
		
		System.out.println(a);
	}

}
