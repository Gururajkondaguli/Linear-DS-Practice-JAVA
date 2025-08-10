package com.guru;

import java.util.*;

public class ArrayOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Get array size
        System.out.print("Enter the size of the array: ");
        int size = sc.nextInt();
        int[] arr = new int[100]; // assuming max 100 elements for simplicity

        // Get array elements
        System.out.println("Enter " + size + " elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        // Menu-driven interface
        while (true) {
            System.out.println("\nChoose an operation:");
            System.out.println("1. Traverse");
            System.out.println("2. Insert");
            System.out.println("3. Delete");
            System.out.println("4. Search");
            System.out.println("5. Sort");
            System.out.println("6. Update");
            System.out.println("0. Exit");
            System.out.print("Your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1: // Traverse
                    System.out.println("Array elements:");
                    for (int i = 0; i < size; i++) {
                        System.out.print(arr[i] + " ");
                    }
                    System.out.println();
                    break;

                case 2: // Insert
                    System.out.print("Enter position to insert (0 to " + size + "): ");
                    int pos = sc.nextInt();
                   if ( pos < 0 || pos > size) {
                        System.out.println("Invalid position!");
                        break;
                    }
                    System.out.print("Enter value to insert: ");
                    int value = sc.nextInt();
                    for (int i = size; i > pos; i--) {
                        arr[i] = arr[i - 1];
                    }
                    arr[pos] = value;
                    size++;
                    System.out.println("Element inserted.");
                    break;

                case 3: // Delete
                    System.out.print("Enter position to delete (0 to " + (size - 1) + "): ");
                    int delPos = sc.nextInt();
                    if (delPos < 0 || delPos >= size) {
                        System.out.println("Invalid position!");
                        break;
                    }
                    for (int i = delPos; i < size - 1; i++) {
                        arr[i] = arr[i + 1];
                    }
                    size--;
                    System.out.println("Element deleted.");
                    break;

                case 4: // Search
                    System.out.print("Enter value to search: ");
                    int searchVal = sc.nextInt();
                    boolean found = false;
                    for (int i = 0; i < size; i++) {
                        if (arr[i] == searchVal) {
                            System.out.println("Found at index: " + i);
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Element not found.");
                    }
                    break;

                case 5: // Sort
                    Arrays.sort(arr, 0, size);
                    System.out.println("Array sorted.");
                    break;

                case 6: // Update
                    System.out.print("Enter index to update (0 to " + (size - 1) + "): ");
                    int updateIdx = sc.nextInt();
                    if (updateIdx < 0 || updateIdx >= size) {
                        System.out.println("Invalid index!");
                        break;
                    }
                    System.out.print("Enter new value: ");
                    arr[updateIdx] = sc.nextInt();
                    System.out.println("Element updated.");
                    break;

                case 0:
                    System.out.println("Exiting program.");
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}