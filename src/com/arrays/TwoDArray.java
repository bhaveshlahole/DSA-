package com.arrays;

import java.util.Scanner;

/*
 * Write a program to print the two D array
 * */
public class TwoDArray {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            // Array Initialization

            int arr[][] = new int[3][4];
            System.out.println("Enter the Array Elements : ");

            // Taking the input for the array

            for (int i = 0; i < arr.length; i++) {
                for (int j = 0; j < arr[i].length; j++) {
                    System.out.println("Provide value for row :" + i + " and Column : " + j);

                    arr[i][j] = sc.nextInt();
                }
            }

            // Printing the Array Elemets
            for (int i = 0; i < arr.length; i++) {
                for (int j = 0; j < arr[i].length; j++) {
                    System.out.print(arr[i][j] + " ");
                }
                System.out.println();
            }
        }

    }
}
