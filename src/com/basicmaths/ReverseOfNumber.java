package com.basicmaths;

import java.util.Scanner;

public class ReverseOfNumber {
static int revNumber(int num)
{
    int revNum = 0;

    while(num !=0)
    {
       int lastDigit = num%10;
       revNum = (revNum * 10) + lastDigit;
       num = num/10;
    }
    return revNum;
}
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number to reverse it : ");
        int num = sc.nextInt();
        System.out.println("original number : " + num);
        System.out.println("Reverse Number is : " + revNumber(num));
    }
}
