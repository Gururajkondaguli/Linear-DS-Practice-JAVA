package DFSA2;

import java.util.Scanner;

public class stack002 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 
		    
		 Scanner scan=new Scanner(System.in);
		 int a=scan.nextInt();
		        int number = a;
		        int result = factorial(number);
		        System.out.println("Factorial of " + number + " is: " + result);
		    }

		    public static int factorial(int n) {
		        if (n == 1) {
		            return 1; // base case
		        } else {
		            return n * factorial(n - 1); // recursive call
		        }
		    }
	 

	 

}
