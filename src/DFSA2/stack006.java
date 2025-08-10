package DFSA2;

 
import java.util.*;

public class stack006 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	 
		   Scanner scan=new Scanner(System.in); int size=scan.nextInt();
		   int size1=scan.nextInt();
		   Queue<Integer> b = new LinkedList<>();

		
			for(int i=1;i<=size1;i++)
			{
				int a=scan.nextInt();
				b.add(a);
			}
		 
			System.out.println(b);

	}

}
