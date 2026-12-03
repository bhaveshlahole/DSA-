package com.arrays;
import java.util.Scanner;
public class TwoDArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr [][] = new int [3][4];
        System.out.println("Enter the Array Elements : ");
        for(int i =0; i<arr.length;i++)
        {
            for(int j=0; j<arr[i].length; j++)
            {
                System.out.println("Provide value for row :" + i+ " and Column : " + j);

                arr[i][j] = sc.nextInt();
            }
        }
        for(int i =0; i<arr.length; i++)
        {
            for(int j=0; j<arr[i].length; j++)
            {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
