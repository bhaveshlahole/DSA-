package com.arrays;

import java.util.Arrays;

/*
 * Write a program to Modify the Array Elements
 * */
public class ArrayElementModification {
    public static void main(String[] args) {
        //Original Array Declaration and Printing with the help of toString Method
        int[] arr = {10, 20, 30, 40, 50, 60};
        System.out.println("Original array Elements are : " + Arrays.toString(arr));

        // Creating new Array and calling the static method of another class
        int[] modifyArr = ArrayModification.modifyArray(arr);
        System.out.println("Modified array Elements are as : " + Arrays.toString(modifyArr));

        // Printing the modified Array

        System.out.println("Now the Array is : " + Arrays.toString(arr));
    }
}

// Class Containing the static modification method of array
class ArrayModification {
    public static int[] modifyArray(int[] arr) {
        arr[0] = 1000;
        arr[1] = 2000;
        return arr;
    }
}