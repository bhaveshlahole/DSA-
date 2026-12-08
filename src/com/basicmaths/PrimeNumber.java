package com.basicmaths;

import java.util.Scanner;

import static java.lang.Math.sqrt;

public class PrimeNumber {
   static boolean isPrime(int num)
    {
        if(num <= 1)
        {
            return false;
        }
        else
        {
            for(int i = 2; i<=sqrt(num);i++)
            {
                if(num % i == 0)  return false;

            }
            return true;
        }

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number to check the it is prime or not : ");
        int num = sc.nextInt();
        System.out.println("Number "+ num+" is prime ? " + isPrime(num));

    }
}
