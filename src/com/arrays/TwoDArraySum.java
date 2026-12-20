package com.arrays;
import java.util.Scanner;
/**
 * Find the sum of 2 D Array
 */

public class TwoDArraySum {
    public static void main(String[] args) {
       try(Scanner sc = new Scanner(System.in)){

            // Array Initialization

           int array [][]  = new int[3][4];
           for (int i = 0; i < array.length; i++) {
               for (int j = 0; j < array[i].length; j++) {
                   System.out.println("Enter the element for row : " + i + " Column : " + j);
                   array[i][j] = sc.nextInt();
               }
           }

           // Printing the Sum of the Array

           int sum = 0;
           for (int i = 0; i < array.length; i++) {
               for (int j = 0; j < array[i].length; j++) {
                   sum = sum + array[i][j];
               }
           }
           System.out.println("Sum of the Element is : " + sum);
       }
    }
}
