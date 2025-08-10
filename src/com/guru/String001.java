package com.guru;
import java.util.*;

public class String001 {

	public static void main(String[] args) 
	{
		 System.out.println("Enter a Alphabet: ");
		 
		 Scanner scan=new Scanner(System.in);
		 String input=scan.nextLine();
		 
		 
		
		 
		 if(input.length()==1)
		 {
			 char ch=input.charAt(0);
			 if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
			 {
				 System.out.println("I am a vowel");
			 }
			 else
			 {
				 System.out.println("I am not a Consonent");
			 }
		 }
		 
		}

}
