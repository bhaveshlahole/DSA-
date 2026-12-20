package com.arrays;

import java.util.Arrays;
import java.util.Scanner;
/*
 * Different ways to create 1 D array and fetching the elements  through
 * 1. Ordinary for loop 2. for each loop 3. toString() method
 * */

public class WaysToCreate1DArray {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter the Size of Array : ");
            int num = sc.nextInt();
            int arr[] = new int[num];

            // Through For Loop
            for (int i = 0; i < arr.length; i++) {
                System.out.print("Enter the Array Element at  : " + (1 + i) + " location ");
                arr[i] = sc.nextInt();
            }

            // Printing input through for loop
            System.out.println("\nPrinting through Ordinary For loop : ");
            for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i] + " ");
            }

            // Printing the array  using for each loop
            System.out.println("\nPrinting array Element through for each loop : ");
            int arr2[] = {1, 2, 3, 4, 5};

            for (int ar : arr2) {
                System.out.print(ar + " ");
            }

            System.out.println("\nPrinting the Array element by using to string method : Arrays.toString(array name) : ");
            System.out.println(Arrays.toString(arr));
        }

    }
}
