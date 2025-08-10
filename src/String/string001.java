package String;

import java.io.Console;
import java.util.Scanner;

public class string001 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scan=new Scanner(System.in);
		String a = scan.nextLine();
		
		 System.out.println("Enter a string");
		if(a.length()==1)
		{
			char ch=Character.toLowerCase(a.charAt(0));
			if(ch == 'a' ||ch == 'e' ||ch == 'i' ||ch == 'o' ||ch == 'u')
			{
				System.out.println("owel");
			}
			else
			{
				System.out.println("not owel");
			}
		}
		else
		{
			System.out.println("enter only one character");
		}
		
		

	}

}
