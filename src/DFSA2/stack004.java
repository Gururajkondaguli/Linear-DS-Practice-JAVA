package DFSA2;

import java.util.Scanner;
import java.util.Stack;

public class stack004 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 Stack<Integer> stack = new Stack<>();
	        Scanner scanner = new Scanner(System.in);
	        int choice;

	        do {
	            System.out.println("\n--- Stack Menu ---");
	            System.out.println("1. Push");
	            System.out.println("2. Pop");
	            System.out.println("3. Peek");
	            System.out.println("4. Display Stack");
	            System.out.println("5. Exit");
	            System.out.print("Enter your choice: ");
	            choice = scanner.nextInt();

	            switch (choice) {
	                case 1:
	                    System.out.print("Enter a number to push: ");
	                    int value = scanner.nextInt();
	                    stack.push(value);
	                    System.out.println(value + " pushed onto the stack.");
	                    break;
	                case 2:
	                    if (!stack.isEmpty()) {
	                        int popped = stack.pop();
	                        System.out.println(popped + " popped from the stack.");
	                    } else {
	                        System.out.println("Stack is empty!");
	                    }
	                    break;
	                case 3:
	                    if (!stack.isEmpty()) {
	                        System.out.println("Top element: " + stack.peek());
	                    } else {
	                        System.out.println("Stack is empty!");
	                    }
	                    break;
	                case 4:
	                    System.out.println("Current Stack: " + stack);
	                    break;
	                case 5:
	                    System.out.println("Exiting...");
	                    break;
	                default:
	                    System.out.println("Invalid choice! Please try again.");
	            }
	        } while (choice != 5);

	       
	}

}
