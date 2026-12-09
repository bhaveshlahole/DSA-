package com.basicmaths;

import java.util.Scanner;

public class PrintinhNPrimeNumber
{
    static void PrimeNumb(int num)
    {
        for(int i=2; i<= num; i++)
        {
            boolean isPrime = isPrimeOrNot(num);
            if(isPrimeOrNot(i))
            {
                System.out.println(i + " is Prime " );
            }
        }


    }
    static boolean isPrimeOrNot(int num)
    {
        for(int i=2; i*i<= num; i++)
        {
            if(num % i == 0)
            {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number to print all prime number until :");
        int num = sc.nextInt();
        PrimeNumb(num);

    }
 }
