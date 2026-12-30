package com.arrays;

import java.util.Arrays;
import java.util.Scanner;

/*
 * Write a program to sort array elements in ascending order
 * */
public class BubbleSort {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {

            System.out.println("Enter the Size of the Array : ");
            int size = sc.nextInt();

            // Array Initialization

            int[] arr = new int[size];

            for (int i = 0; i < arr.length; i++) {
                System.out.println("Enter the Array Element at position : " + (i + 1));
                arr[i] = sc.nextInt();
            }
            // Printing array elements in their natural order
            System.out.println("Original Data : " + Arrays.toString(arr));
            // Swapping logic
            int temp ;
            for (int i = 0; i < arr.length; i++) {
                for (int j = i + 1; j < arr.length; j++) {
                    if (arr[i] > arr[j]) {
                        temp = arr[i];
                        arr[i] = arr[j];
                        arr[j] = temp;
                    }
                }
            }
            System.out.println("Array Elements in ascending order : " + Arrays.toString(arr));
        }
    }
}
