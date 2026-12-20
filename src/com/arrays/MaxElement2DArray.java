package com.arrays;
/*
* Find the Max Element in the array
* */
public class MaxElement2DArray {
    public static void main(String[] args) {
        // Initialization of the array
        int[][] arr = {{1, 2, 3}, {20, 21, 23}};
        int maxVal = arr[0][0];

        //Printing the array Element
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] > maxVal) {
                    maxVal = arr[i][j];
                }
            }

        }
        System.out.println("Max Value is : " + maxVal);
    }
}
