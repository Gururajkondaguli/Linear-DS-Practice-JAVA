package DFSA2;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class queue001 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in); 
		int size=scan.nextInt();
		Queue<Integer> b=new LinkedList<>();
		 
		for(int i=1;i<=size;i++)
		{
			
			int value = scan.nextInt();
			b.add(value);
		}
		System.out.println("insert element at end");
		
		int value1 = scan.nextInt();
		b.add(value1);
		
		 
		
		
		
		 System.out.println(b);
		
	}

}
