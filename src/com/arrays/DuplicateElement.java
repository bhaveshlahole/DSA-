package com.arrays;
import java.util.Arrays;
/*
* Write A Program to find the duplicate element in the array
* */
public class DuplicateElement {
    public static void main(String[] args) {

        // Array Declaration
        int [] arr = {10,20,30,40,10,20,50};
        System.out.println("Original Array : " + Arrays.toString(arr));
        for(int i = 0; i<arr.length; i++)
        {
            for(int j = i+1; i<arr.length; j++)
            {
                // Condition to find duplicate array element

                if(arr[i] == arr[j])
                {
                    System.out.println("Duplicate Element is found :"+arr[j]);
                    break;
                }
            }
        }
    }
}
