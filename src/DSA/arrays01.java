package DSA;

import java.util.Scanner;

public class arrays01 
{

	public static void main(String[] args) 
	{
		 
		Scanner scan=new Scanner(System.in);
		System.out.println("enter row");
		int row=scan.nextInt();
		System.out.println("enter column");
		int column=scan.nextInt();
		int[][] ar=new int[row][column];
		
		for(int i=0;i<row;i++)
		{
			for(int j=0;j<column;j++)
			{
				 System.out.print("Element [" + i + "][" + j + "]: ");
				ar[i][j]=scan.nextInt();
			}
		}
		
		for(int i=0;i<row;i++)
		{
			for(int j=0;j<column;j++)
			{
				System.out.print(ar[i][j] + " ");
			}
			System.out.println();
		}

	}

}
