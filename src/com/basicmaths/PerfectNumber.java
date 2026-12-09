package com.basicmaths;

import java.util.Scanner;

public class PerfectNumber {
    static boolean isPerfectNumber(int num)
    {
        int sum = 1;
        int original = num;

        for(int i = 2; i*i<= num; i++)

        {
            if(num % i == 0)
            {
              int firstFactor =   i ;
              int secondFactor = num/i;
              sum +=  firstFactor+secondFactor;
            }
        }
        return sum == original;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number to check it is Perfecr number or not : ");
        int num = sc.nextInt();
        System.out.println("The number is Perfect number : " + isPerfectNumber(num));

    }
}
