package DFSA2;
import java.util.*;

public class stack001 {

	public static void main(String[] args) 
	{
		 
//		Scanner scan=new Scanner(System.in);
//		System.out.println("enter size");
//		int size=scan.nextInt();
		
		Guru<Integer> stack=new Guru<>();
		
		
//		System.out.println("push a value");
//		for(int i=1;i<=size;i++)
//		{
//			 
//			short a=scan.nextShort();
//			stack.push(a);
//		}
//		System.out.println(stack);
		
		stack.push(1);
		stack.push(2);
		stack.push(3);
		stack.push(4);
		stack.push(5);
		
		 
		
		System.out.println(stack.capacity());
		
		for(Integer a:stack)
		{
			System.out.println(a);
		}
		

		System.out.println("peek" + stack.peek());
		System.out.println("empty " + stack.isEmpty());
		System.out.println("size" + stack.size());
		System.out.println("search " + stack.search(3));
		stack.pop();
		System.out.println();
		
		
		System.out.println("after");
		for(Integer b:stack)
		{
			System.out.println(b);
		}
 

	}

}
