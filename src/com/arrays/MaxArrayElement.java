package com.arrays;

import java.util.Scanner;

public class MaxArrayElement {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter the Size of the Array : ");
            int num = sc.nextInt();
            int[] arr = new int[num];
            System.out.println("Enter the Elements : ");
            for (int i = 0; i < num; i++) {
                arr[i] = sc.nextInt();
            }

            int maxVal = arr[0];
            for (int i = 0; i < num; i++) {

                if (arr[i] > maxVal) {
                    maxVal = arr[i];
                }
            }
            System.out.println("Maximum value in the element is : " + maxVal);
        }
    }
}


