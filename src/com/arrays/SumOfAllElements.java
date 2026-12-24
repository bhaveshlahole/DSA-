package com.arrays;
import java.util.Scanner;

public class SumOfAllElements {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter the Size of the array : ");
            int size = sc.nextInt();
            int[] arr = new int[size];

            // Initialization of the array

            for (int i = 0; i < arr.length; i++) {
                System.out.println("Enter the elements to be inserted in array : ");
                arr[i] = sc.nextInt();
                sc.nextLine();
            }

            // Printing the Array Elements
            System.out.print("Printing the array Elements : ");
            for (int i = 0; i < size; i++) {
                System.out.print(arr[i] + " ");
            }

            // Calculating the sum of array elements

            int sum = 0;
            for (int j : arr) {
                sum = sum + j;
            }
            System.out.println("\nSum of Element in the array is : " + sum);
        }
    }
}
