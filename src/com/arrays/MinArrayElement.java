package com.arrays;
import java.util.*;
/*
* Finding the minimum element in the array
* */
public class MinArrayElement {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {

            System.out.println("Enter the value to add in num : ");
            int num = sc.nextInt();
            // Array Initialization
            int arr[] = new int[num];
            for (int i = 0; i < num; i++) {
                arr[i] = sc.nextInt();
            }

            int minEle = arr[0];
            for (int i = 0; i < num; i++) {
                if (minEle > arr[i]) {
                    minEle = arr[i];
                }
            }
            System.out.println("Min element is : " + minEle);
        }

    }
}
