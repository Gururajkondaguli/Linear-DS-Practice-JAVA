//package DSA;
//
//import java.util.Scanner;
//
//public class arrays {
//
//	public static void main(String[] args) 
//	{
//		System.out.println("Enter the array");
//		Scanner scan=new Scanner(System.in);
//		int size=scan.nextInt();
//		
//		int ar[]=new int[size];
//		 
//				
//				for(int i=0;i<=size-1;i++)
//				{
//					ar[i]=scan.nextInt();
//				}
//				
//				
//			 
//				for(int i=0;i<=size-1;i++)
//				{
//				 
//					System.out.print(ar[i] + " ");
//				}
//
//	}
//
//}

package DSA;
import java.util.Scanner;

public class arrays {
    public static void main(String[] args) {
        // Take input for number of rows and columns
        System.out.println("Enter the array size (rows and columns):");
        Scanner scan = new Scanner(System.in);
        int row = scan.nextInt();
        int col = scan.nextInt();

        // Create a 2D array of characters
        char[][] nh = new char[row][col];

        // Take input for each character in the 2D array
        System.out.println("Enter " + row * col + " characters (single letters):");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                nh[i][j] = scan.next().charAt(0);  // Read a single character
            }
        }

        // Print the 2D array
        System.out.println("The 2D array of characters is:");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print(nh[i][j] + " ");
            }
            System.out.println(); // Move to the next line after each row
        }
    }
}


