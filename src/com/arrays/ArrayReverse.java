package com.arrays;
import java.util.Scanner;

/**
 * Write a Program to print array element in reverse order
 */

public class ArrayReverse {
    public static void main(String[] args) {

        try(Scanner sc = new Scanner(System.in)){
            System.out.println("Enter the Size of the Array : ");

            // Array Initialization
            int arrSize = sc.nextInt();
            int [] arr = new int[arrSize];

            // Taking input from users
            for(int i = 0; i< arr.length; i++){
                System.out.print("Enter the array element at position : "+(1+i) + " ");
                arr[i] = sc.nextInt();
            }

            // Printing the array elements in there order
            System.out.println("Printing the array element :");
            for(int i : arr) {
                System.out.print(i + " ");
            }

            // Printing the array element in the reverse order

            System.out.println("\nReversing the Element of the array ");
            for(int i = arr.length - 1; i>= 0 ; i--){
                System.out.print(arr[i]+ " ");
            }
        }
    }
}
