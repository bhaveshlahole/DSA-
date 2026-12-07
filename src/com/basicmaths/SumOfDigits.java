package com.basicmaths;

import java.util.Scanner;

public class SumOfDigits {
    static void eachDigitSum(int num)
    {
        int sum = 0;
        while(num!=0)
        {
            int lastDigit = num % 10;
            sum = sum + lastDigit;
            num = num/10;
        }
        System.out.println("Sum of all digits is : "+ sum);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number to find each digit sum :");
        int num = sc.nextInt();
        eachDigitSum(num);
    }
}
