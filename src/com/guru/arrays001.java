package com.guru;

import java.util.Scanner;

public class arrays001 {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.println("enter the size of array");
		int size=scan.nextInt();
		int[] ar=new int[size];
		
		
		System.out.println("enter the elemets");
		for(int i=0;i<=size-1;i++)
		{
			ar[i]=scan.nextInt();
		}
		System.out.println("The array elements are");
		for(int i=0;i<=size-1;i++)
		{
			 System.out.print(ar[i] + " ");
		}

	}

}
