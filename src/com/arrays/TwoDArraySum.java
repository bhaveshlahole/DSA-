package com.arrays;
import java.util.Scanner;
public class TwoDArraySum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int [][] arry = new int [3][4];
        for(int i=0; i<arry.length; i++)
        {
            for(int j= 0; j< arry[i].length; j++)
            {
                System.out.println("Enter the element for row : " + i + " Column : " + j);
                arry[i][j] = sc.nextInt();
            }
        }
        int sum = 0;
        for(int i = 0; i< arry.length; i++)
        {
            for(int j=0 ;j< arry[i].length; j++)
            {
                sum = sum + arry[i][j];
            }
        }
        System.out.println("Sum of the Element is : "  + sum);
    }
}
